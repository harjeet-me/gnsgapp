package org.gnsg.v1.repository;

import java.util.List;
import java.util.Optional;
import org.gnsg.v1.domain.CalendarEvent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the CalendarEvent entity.
 */
@Repository
public interface CalendarEventRepository extends JpaRepository<CalendarEvent, Long>, JpaSpecificationExecutor<CalendarEvent> {
    default Optional<CalendarEvent> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<CalendarEvent> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<CalendarEvent> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select calendarEvent from CalendarEvent calendarEvent left join fetch calendarEvent.booking left join fetch calendarEvent.anandKarajBooking",
        countQuery = "select count(calendarEvent) from CalendarEvent calendarEvent"
    )
    Page<CalendarEvent> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select calendarEvent from CalendarEvent calendarEvent left join fetch calendarEvent.booking left join fetch calendarEvent.anandKarajBooking"
    )
    List<CalendarEvent> findAllWithToOneRelationships();

    @Query(
        "select calendarEvent from CalendarEvent calendarEvent left join fetch calendarEvent.booking left join fetch calendarEvent.anandKarajBooking where calendarEvent.id =:id"
    )
    Optional<CalendarEvent> findOneWithToOneRelationships(@Param("id") Long id);
}
