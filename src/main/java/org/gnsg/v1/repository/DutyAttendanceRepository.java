package org.gnsg.v1.repository;

import java.util.List;
import java.util.Optional;
import org.gnsg.v1.domain.DutyAttendance;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DutyAttendance entity.
 */
@Repository
public interface DutyAttendanceRepository extends JpaRepository<DutyAttendance, Long>, JpaSpecificationExecutor<DutyAttendance> {
    default Optional<DutyAttendance> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<DutyAttendance> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<DutyAttendance> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select dutyAttendance from DutyAttendance dutyAttendance left join fetch dutyAttendance.granthi",
        countQuery = "select count(dutyAttendance) from DutyAttendance dutyAttendance"
    )
    Page<DutyAttendance> findAllWithToOneRelationships(Pageable pageable);

    @Query("select dutyAttendance from DutyAttendance dutyAttendance left join fetch dutyAttendance.granthi")
    List<DutyAttendance> findAllWithToOneRelationships();

    @Query("select dutyAttendance from DutyAttendance dutyAttendance left join fetch dutyAttendance.granthi where dutyAttendance.id =:id")
    Optional<DutyAttendance> findOneWithToOneRelationships(@Param("id") Long id);
}
