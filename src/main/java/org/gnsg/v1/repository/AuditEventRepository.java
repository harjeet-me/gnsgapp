package org.gnsg.v1.repository;

import org.gnsg.v1.domain.AuditEvent;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AuditEvent entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AuditEventRepository extends JpaRepository<AuditEvent, Long>, JpaSpecificationExecutor<AuditEvent> {}
