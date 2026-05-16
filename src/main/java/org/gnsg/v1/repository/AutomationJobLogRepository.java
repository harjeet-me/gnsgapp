package org.gnsg.v1.repository;

import org.gnsg.v1.domain.AutomationJobLog;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AutomationJobLog entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AutomationJobLogRepository extends JpaRepository<AutomationJobLog, Long>, JpaSpecificationExecutor<AutomationJobLog> {}
