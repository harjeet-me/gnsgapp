package org.gnsg.v1.repository;

import java.util.List;
import java.util.Optional;
import org.gnsg.v1.domain.RosterDuty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the RosterDuty entity.
 */
@Repository
public interface RosterDutyRepository extends JpaRepository<RosterDuty, Long>, JpaSpecificationExecutor<RosterDuty> {
    default Optional<RosterDuty> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<RosterDuty> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<RosterDuty> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select rosterDuty from RosterDuty rosterDuty left join fetch rosterDuty.assignedGranthi left join fetch rosterDuty.booking left join fetch rosterDuty.anandKarajBooking",
        countQuery = "select count(rosterDuty) from RosterDuty rosterDuty"
    )
    Page<RosterDuty> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select rosterDuty from RosterDuty rosterDuty left join fetch rosterDuty.assignedGranthi left join fetch rosterDuty.booking left join fetch rosterDuty.anandKarajBooking"
    )
    List<RosterDuty> findAllWithToOneRelationships();

    @Query(
        "select rosterDuty from RosterDuty rosterDuty left join fetch rosterDuty.assignedGranthi left join fetch rosterDuty.booking left join fetch rosterDuty.anandKarajBooking where rosterDuty.id =:id"
    )
    Optional<RosterDuty> findOneWithToOneRelationships(@Param("id") Long id);
}
