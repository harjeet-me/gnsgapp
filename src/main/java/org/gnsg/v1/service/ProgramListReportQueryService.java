package org.gnsg.v1.service;

import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.ProgramListReport;
import org.gnsg.v1.repository.ProgramListReportRepository;
import org.gnsg.v1.service.criteria.ProgramListReportCriteria;
import org.gnsg.v1.service.dto.ProgramListReportDTO;
import org.gnsg.v1.service.mapper.ProgramListReportMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link ProgramListReport} entities in the database.
 * The main input is a {@link ProgramListReportCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProgramListReportDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProgramListReportQueryService extends QueryService<ProgramListReport> {

    private static final Logger LOG = LoggerFactory.getLogger(ProgramListReportQueryService.class);

    private final ProgramListReportRepository programListReportRepository;

    private final ProgramListReportMapper programListReportMapper;

    public ProgramListReportQueryService(
        ProgramListReportRepository programListReportRepository,
        ProgramListReportMapper programListReportMapper
    ) {
        this.programListReportRepository = programListReportRepository;
        this.programListReportMapper = programListReportMapper;
    }

    /**
     * Return a {@link Page} of {@link ProgramListReportDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProgramListReportDTO> findByCriteria(ProgramListReportCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProgramListReport> specification = createSpecification(criteria);
        return programListReportRepository.findAll(specification, page).map(programListReportMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProgramListReportCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProgramListReport> specification = createSpecification(criteria);
        return programListReportRepository.count(specification);
    }

    /**
     * Function to convert {@link ProgramListReportCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProgramListReport> createSpecification(ProgramListReportCriteria criteria) {
        Specification<ProgramListReport> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), ProgramListReport_.id),
                buildStringSpecification(criteria.getReportName(), ProgramListReport_.reportName),
                buildSpecification(criteria.getReportType(), ProgramListReport_.reportType),
                buildRangeSpecification(criteria.getPeriodStartDate(), ProgramListReport_.periodStartDate),
                buildRangeSpecification(criteria.getPeriodEndDate(), ProgramListReport_.periodEndDate),
                buildRangeSpecification(criteria.getGeneratedAt(), ProgramListReport_.generatedAt),
                buildStringSpecification(criteria.getGeneratedBy(), ProgramListReport_.generatedBy),
                buildSpecification(criteria.getExportFormat(), ProgramListReport_.exportFormat),
                buildRangeSpecification(criteria.getTotalPrograms(), ProgramListReport_.totalPrograms),
                buildRangeSpecification(criteria.getTotalAnandKaraj(), ProgramListReport_.totalAnandKaraj),
                buildRangeSpecification(criteria.getTotalFuneral(), ProgramListReport_.totalFuneral),
                buildRangeSpecification(criteria.getTotalAkhandPath(), ProgramListReport_.totalAkhandPath),
                buildRangeSpecification(criteria.getTotalSehajPath(), ProgramListReport_.totalSehajPath),
                buildStringSpecification(criteria.getIncludedCategories(), ProgramListReport_.includedCategories),
                buildStringSpecification(criteria.getIncludedLocations(), ProgramListReport_.includedLocations),
                buildStringSpecification(criteria.getIncludedGranthis(), ProgramListReport_.includedGranthis)
            );
        }
        return specification;
    }
}
