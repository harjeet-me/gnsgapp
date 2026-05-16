package org.gnsg.v1.repository;

import org.gnsg.v1.domain.ProgramListReport;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProgramListReport entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ProgramListReportRepository extends JpaRepository<ProgramListReport, Long>, JpaSpecificationExecutor<ProgramListReport> {}
