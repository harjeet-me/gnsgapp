package org.gnsg.v1.repository;

import java.util.List;
import java.util.Optional;
import org.gnsg.v1.domain.VolunteerDuty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the VolunteerDuty entity.
 */
@Repository
public interface VolunteerDutyRepository extends JpaRepository<VolunteerDuty, Long>, JpaSpecificationExecutor<VolunteerDuty> {
    default Optional<VolunteerDuty> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<VolunteerDuty> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<VolunteerDuty> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select volunteerDuty from VolunteerDuty volunteerDuty left join fetch volunteerDuty.booking left join fetch volunteerDuty.anandKarajBooking",
        countQuery = "select count(volunteerDuty) from VolunteerDuty volunteerDuty"
    )
    Page<VolunteerDuty> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select volunteerDuty from VolunteerDuty volunteerDuty left join fetch volunteerDuty.booking left join fetch volunteerDuty.anandKarajBooking"
    )
    List<VolunteerDuty> findAllWithToOneRelationships();

    @Query(
        "select volunteerDuty from VolunteerDuty volunteerDuty left join fetch volunteerDuty.booking left join fetch volunteerDuty.anandKarajBooking where volunteerDuty.id =:id"
    )
    Optional<VolunteerDuty> findOneWithToOneRelationships(@Param("id") Long id);
}
