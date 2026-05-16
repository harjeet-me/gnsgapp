package org.gnsg.v1.repository;

import org.gnsg.v1.domain.ReportSnapshot;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ReportSnapshot entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ReportSnapshotRepository extends JpaRepository<ReportSnapshot, Long>, JpaSpecificationExecutor<ReportSnapshot> {}
