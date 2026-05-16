package org.gnsg.v1.service;

import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.AutomationJobLog;
import org.gnsg.v1.repository.AutomationJobLogRepository;
import org.gnsg.v1.service.criteria.AutomationJobLogCriteria;
import org.gnsg.v1.service.dto.AutomationJobLogDTO;
import org.gnsg.v1.service.mapper.AutomationJobLogMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link AutomationJobLog} entities in the database.
 * The main input is a {@link AutomationJobLogCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link AutomationJobLogDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class AutomationJobLogQueryService extends QueryService<AutomationJobLog> {

    private static final Logger LOG = LoggerFactory.getLogger(AutomationJobLogQueryService.class);

    private final AutomationJobLogRepository automationJobLogRepository;

    private final AutomationJobLogMapper automationJobLogMapper;

    public AutomationJobLogQueryService(
        AutomationJobLogRepository automationJobLogRepository,
        AutomationJobLogMapper automationJobLogMapper
    ) {
        this.automationJobLogRepository = automationJobLogRepository;
        this.automationJobLogMapper = automationJobLogMapper;
    }

    /**
     * Return a {@link Page} of {@link AutomationJobLogDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<AutomationJobLogDTO> findByCriteria(AutomationJobLogCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<AutomationJobLog> specification = createSpecification(criteria);
        return automationJobLogRepository.findAll(specification, page).map(automationJobLogMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AutomationJobLogCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<AutomationJobLog> specification = createSpecification(criteria);
        return automationJobLogRepository.count(specification);
    }

    /**
     * Function to convert {@link AutomationJobLogCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<AutomationJobLog> createSpecification(AutomationJobLogCriteria criteria) {
        Specification<AutomationJobLog> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), AutomationJobLog_.id),
                buildStringSpecification(criteria.getJobName(), AutomationJobLog_.jobName),
                buildStringSpecification(criteria.getJobType(), AutomationJobLog_.jobType),
                buildStringSpecification(criteria.getReferenceType(), AutomationJobLog_.referenceType),
                buildStringSpecification(criteria.getReferenceNo(), AutomationJobLog_.referenceNo),
                buildSpecification(criteria.getStatus(), AutomationJobLog_.status),
                buildRangeSpecification(criteria.getStartedAt(), AutomationJobLog_.startedAt),
                buildRangeSpecification(criteria.getFinishedAt(), AutomationJobLog_.finishedAt),
                buildRangeSpecification(criteria.getRecordsProcessed(), AutomationJobLog_.recordsProcessed),
                buildRangeSpecification(criteria.getSuccessCount(), AutomationJobLog_.successCount),
                buildRangeSpecification(criteria.getFailureCount(), AutomationJobLog_.failureCount),
                buildRangeSpecification(criteria.getCreatedDate(), AutomationJobLog_.createdDate),
                buildStringSpecification(criteria.getCreatedBy(), AutomationJobLog_.createdBy)
            );
        }
        return specification;
    }
}
