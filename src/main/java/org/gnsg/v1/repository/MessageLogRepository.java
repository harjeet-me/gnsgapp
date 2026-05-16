package org.gnsg.v1.repository;

import org.gnsg.v1.domain.MessageLog;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MessageLog entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MessageLogRepository extends JpaRepository<MessageLog, Long>, JpaSpecificationExecutor<MessageLog> {}
