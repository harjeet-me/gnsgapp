package org.gnsg.v1.repository;

import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.gnsg.v1.domain.Booking;
import org.gnsg.v1.domain.enumeration.BookingStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Booking entity.
 */
@Repository
public interface BookingRepository extends JpaRepository<Booking, Long>, JpaSpecificationExecutor<Booking> {
    boolean existsByReferenceNo(String referenceNo);

    boolean existsByReferenceNoAndIdNot(String referenceNo, Long id);

    default Optional<Booking> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Booking> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Booking> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select booking from Booking booking left join fetch booking.programDefinition left join fetch booking.location left join fetch booking.assignedGranthi",
        countQuery = "select count(booking) from Booking booking"
    )
    Page<Booking> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select booking from Booking booking left join fetch booking.programDefinition left join fetch booking.location left join fetch booking.assignedGranthi"
    )
    List<Booking> findAllWithToOneRelationships();

    @Query(
        "select booking from Booking booking left join fetch booking.programDefinition left join fetch booking.location left join fetch booking.assignedGranthi where booking.id =:id"
    )
    Optional<Booking> findOneWithToOneRelationships(@Param("id") Long id);

    @Query(
        "select (count(booking) > 0) from Booking booking " +
            "where (:excludedBookingId is null or booking.id <> :excludedBookingId) " +
            "and (booking.archived is null or booking.archived = false) " +
            "and booking.status in :blockingStatuses " +
            "and booking.startTime < :endTime " +
            "and booking.endTime > :startTime " +
            "and booking.location.id = :locationId"
    )
    boolean existsConflictingBooking(
        @Param("excludedBookingId") Long excludedBookingId,
        @Param("startTime") ZonedDateTime startTime,
        @Param("endTime") ZonedDateTime endTime,
        @Param("locationId") Long locationId,
        @Param("blockingStatuses") Collection<BookingStatus> blockingStatuses
    );
}
