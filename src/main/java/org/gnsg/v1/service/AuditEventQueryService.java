package org.gnsg.v1.service;

import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.AuditEvent;
import org.gnsg.v1.repository.AuditEventRepository;
import org.gnsg.v1.service.criteria.AuditEventCriteria;
import org.gnsg.v1.service.dto.AuditEventDTO;
import org.gnsg.v1.service.mapper.AuditEventMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link AuditEvent} entities in the database.
 * The main input is a {@link AuditEventCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link AuditEventDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class AuditEventQueryService extends QueryService<AuditEvent> {

    private static final Logger LOG = LoggerFactory.getLogger(AuditEventQueryService.class);

    private final AuditEventRepository auditEventRepository;

    private final AuditEventMapper auditEventMapper;

    public AuditEventQueryService(AuditEventRepository auditEventRepository, AuditEventMapper auditEventMapper) {
        this.auditEventRepository = auditEventRepository;
        this.auditEventMapper = auditEventMapper;
    }

    /**
     * Return a {@link Page} of {@link AuditEventDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<AuditEventDTO> findByCriteria(AuditEventCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<AuditEvent> specification = createSpecification(criteria);
        return auditEventRepository.findAll(specification, page).map(auditEventMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AuditEventCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<AuditEvent> specification = createSpecification(criteria);
        return auditEventRepository.count(specification);
    }

    /**
     * Function to convert {@link AuditEventCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<AuditEvent> createSpecification(AuditEventCriteria criteria) {
        Specification<AuditEvent> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), AuditEvent_.id),
                buildStringSpecification(criteria.getEntityName(), AuditEvent_.entityName),
                buildStringSpecification(criteria.getEntityId(), AuditEvent_.entityId),
                buildStringSpecification(criteria.getAction(), AuditEvent_.action),
                buildStringSpecification(criteria.getChangedBy(), AuditEvent_.changedBy),
                buildRangeSpecification(criteria.getChangedAt(), AuditEvent_.changedAt),
                buildStringSpecification(criteria.getIpAddress(), AuditEvent_.ipAddress),
                buildStringSpecification(criteria.getUserAgent(), AuditEvent_.userAgent)
            );
        }
        return specification;
    }
}
