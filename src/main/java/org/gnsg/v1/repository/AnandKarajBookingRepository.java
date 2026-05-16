package org.gnsg.v1.repository;

import java.util.List;
import java.util.Optional;
import org.gnsg.v1.domain.AnandKarajBooking;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AnandKarajBooking entity.
 */
@Repository
public interface AnandKarajBookingRepository extends JpaRepository<AnandKarajBooking, Long>, JpaSpecificationExecutor<AnandKarajBooking> {
    default Optional<AnandKarajBooking> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<AnandKarajBooking> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<AnandKarajBooking> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select anandKarajBooking from AnandKarajBooking anandKarajBooking left join fetch anandKarajBooking.location left join fetch anandKarajBooking.assignedGranthi",
        countQuery = "select count(anandKarajBooking) from AnandKarajBooking anandKarajBooking"
    )
    Page<AnandKarajBooking> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select anandKarajBooking from AnandKarajBooking anandKarajBooking left join fetch anandKarajBooking.location left join fetch anandKarajBooking.assignedGranthi"
    )
    List<AnandKarajBooking> findAllWithToOneRelationships();

    @Query(
        "select anandKarajBooking from AnandKarajBooking anandKarajBooking left join fetch anandKarajBooking.location left join fetch anandKarajBooking.assignedGranthi where anandKarajBooking.id =:id"
    )
    Optional<AnandKarajBooking> findOneWithToOneRelationships(@Param("id") Long id);
}
