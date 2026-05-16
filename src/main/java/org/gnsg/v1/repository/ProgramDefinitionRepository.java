package org.gnsg.v1.repository;

import org.gnsg.v1.domain.ProgramDefinition;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProgramDefinition entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ProgramDefinitionRepository extends JpaRepository<ProgramDefinition, Long>, JpaSpecificationExecutor<ProgramDefinition> {}
