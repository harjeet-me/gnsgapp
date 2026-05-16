package org.gnsg.v1.service;

import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.ReportSnapshot;
import org.gnsg.v1.repository.ReportSnapshotRepository;
import org.gnsg.v1.service.criteria.ReportSnapshotCriteria;
import org.gnsg.v1.service.dto.ReportSnapshotDTO;
import org.gnsg.v1.service.mapper.ReportSnapshotMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link ReportSnapshot} entities in the database.
 * The main input is a {@link ReportSnapshotCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ReportSnapshotDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ReportSnapshotQueryService extends QueryService<ReportSnapshot> {

    private static final Logger LOG = LoggerFactory.getLogger(ReportSnapshotQueryService.class);

    private final ReportSnapshotRepository reportSnapshotRepository;

    private final ReportSnapshotMapper reportSnapshotMapper;

    public ReportSnapshotQueryService(ReportSnapshotRepository reportSnapshotRepository, ReportSnapshotMapper reportSnapshotMapper) {
        this.reportSnapshotRepository = reportSnapshotRepository;
        this.reportSnapshotMapper = reportSnapshotMapper;
    }

    /**
     * Return a {@link Page} of {@link ReportSnapshotDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ReportSnapshotDTO> findByCriteria(ReportSnapshotCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ReportSnapshot> specification = createSpecification(criteria);
        return reportSnapshotRepository.findAll(specification, page).map(reportSnapshotMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ReportSnapshotCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ReportSnapshot> specification = createSpecification(criteria);
        return reportSnapshotRepository.count(specification);
    }

    /**
     * Function to convert {@link ReportSnapshotCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ReportSnapshot> createSpecification(ReportSnapshotCriteria criteria) {
        Specification<ReportSnapshot> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), ReportSnapshot_.id),
                buildSpecification(criteria.getReportType(), ReportSnapshot_.reportType),
                buildStringSpecification(criteria.getReportName(), ReportSnapshot_.reportName),
                buildRangeSpecification(criteria.getPeriodStartDate(), ReportSnapshot_.periodStartDate),
                buildRangeSpecification(criteria.getPeriodEndDate(), ReportSnapshot_.periodEndDate),
                buildStringSpecification(criteria.getGeneratedFor(), ReportSnapshot_.generatedFor),
                buildSpecification(criteria.getExportFormat(), ReportSnapshot_.exportFormat),
                buildRangeSpecification(criteria.getTotalBookings(), ReportSnapshot_.totalBookings),
                buildRangeSpecification(criteria.getTotalDuties(), ReportSnapshot_.totalDuties),
                buildRangeSpecification(criteria.getTotalCompletedDuties(), ReportSnapshot_.totalCompletedDuties),
                buildRangeSpecification(criteria.getTotalDeclinedDuties(), ReportSnapshot_.totalDeclinedDuties),
                buildRangeSpecification(criteria.getTotalAbsentDuties(), ReportSnapshot_.totalAbsentDuties),
                buildRangeSpecification(criteria.getTotalPaymentAmount(), ReportSnapshot_.totalPaymentAmount),
                buildRangeSpecification(criteria.getGeneratedAt(), ReportSnapshot_.generatedAt),
                buildStringSpecification(criteria.getGeneratedBy(), ReportSnapshot_.generatedBy)
            );
        }
        return specification;
    }
}
