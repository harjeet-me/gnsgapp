package org.gnsg.v1.repository;

import java.util.List;
import java.util.Optional;
import org.gnsg.v1.domain.RecurringProgram;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the RecurringProgram entity.
 */
@Repository
public interface RecurringProgramRepository extends JpaRepository<RecurringProgram, Long>, JpaSpecificationExecutor<RecurringProgram> {
    default Optional<RecurringProgram> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<RecurringProgram> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<RecurringProgram> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select recurringProgram from RecurringProgram recurringProgram left join fetch recurringProgram.programDefinition left join fetch recurringProgram.location",
        countQuery = "select count(recurringProgram) from RecurringProgram recurringProgram"
    )
    Page<RecurringProgram> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select recurringProgram from RecurringProgram recurringProgram left join fetch recurringProgram.programDefinition left join fetch recurringProgram.location"
    )
    List<RecurringProgram> findAllWithToOneRelationships();

    @Query(
        "select recurringProgram from RecurringProgram recurringProgram left join fetch recurringProgram.programDefinition left join fetch recurringProgram.location where recurringProgram.id =:id"
    )
    Optional<RecurringProgram> findOneWithToOneRelationships(@Param("id") Long id);
}
