package org.gnsg.v1.service;

import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.ActivityLog;
import org.gnsg.v1.repository.ActivityLogRepository;
import org.gnsg.v1.service.criteria.ActivityLogCriteria;
import org.gnsg.v1.service.dto.ActivityLogDTO;
import org.gnsg.v1.service.mapper.ActivityLogMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link ActivityLog} entities in the database.
 * The main input is a {@link ActivityLogCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ActivityLogDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ActivityLogQueryService extends QueryService<ActivityLog> {

    private static final Logger LOG = LoggerFactory.getLogger(ActivityLogQueryService.class);

    private final ActivityLogRepository activityLogRepository;

    private final ActivityLogMapper activityLogMapper;

    public ActivityLogQueryService(ActivityLogRepository activityLogRepository, ActivityLogMapper activityLogMapper) {
        this.activityLogRepository = activityLogRepository;
        this.activityLogMapper = activityLogMapper;
    }

    /**
     * Return a {@link Page} of {@link ActivityLogDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ActivityLogDTO> findByCriteria(ActivityLogCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ActivityLog> specification = createSpecification(criteria);
        return activityLogRepository.findAll(specification, page).map(activityLogMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ActivityLogCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ActivityLog> specification = createSpecification(criteria);
        return activityLogRepository.count(specification);
    }

    /**
     * Function to convert {@link ActivityLogCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ActivityLog> createSpecification(ActivityLogCriteria criteria) {
        Specification<ActivityLog> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), ActivityLog_.id),
                buildStringSpecification(criteria.getReferenceType(), ActivityLog_.referenceType),
                buildStringSpecification(criteria.getReferenceNo(), ActivityLog_.referenceNo),
                buildStringSpecification(criteria.getActivityType(), ActivityLog_.activityType),
                buildStringSpecification(criteria.getPerformedBy(), ActivityLog_.performedBy),
                buildRangeSpecification(criteria.getPerformedAt(), ActivityLog_.performedAt),
                buildRangeSpecification(criteria.getCreatedDate(), ActivityLog_.createdDate)
            );
        }
        return specification;
    }
}
