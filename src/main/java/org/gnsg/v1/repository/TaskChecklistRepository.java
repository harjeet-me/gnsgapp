package org.gnsg.v1.repository;

import org.gnsg.v1.domain.TaskChecklist;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TaskChecklist entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TaskChecklistRepository extends JpaRepository<TaskChecklist, Long>, JpaSpecificationExecutor<TaskChecklist> {}
