package org.gnsg.v1.service;

import jakarta.persistence.criteria.JoinType;
import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.GranthiPortalPreference;
import org.gnsg.v1.repository.GranthiPortalPreferenceRepository;
import org.gnsg.v1.service.criteria.GranthiPortalPreferenceCriteria;
import org.gnsg.v1.service.dto.GranthiPortalPreferenceDTO;
import org.gnsg.v1.service.mapper.GranthiPortalPreferenceMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link GranthiPortalPreference} entities in the database.
 * The main input is a {@link GranthiPortalPreferenceCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link GranthiPortalPreferenceDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class GranthiPortalPreferenceQueryService extends QueryService<GranthiPortalPreference> {

    private static final Logger LOG = LoggerFactory.getLogger(GranthiPortalPreferenceQueryService.class);

    private final GranthiPortalPreferenceRepository granthiPortalPreferenceRepository;

    private final GranthiPortalPreferenceMapper granthiPortalPreferenceMapper;

    public GranthiPortalPreferenceQueryService(
        GranthiPortalPreferenceRepository granthiPortalPreferenceRepository,
        GranthiPortalPreferenceMapper granthiPortalPreferenceMapper
    ) {
        this.granthiPortalPreferenceRepository = granthiPortalPreferenceRepository;
        this.granthiPortalPreferenceMapper = granthiPortalPreferenceMapper;
    }

    /**
     * Return a {@link Page} of {@link GranthiPortalPreferenceDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<GranthiPortalPreferenceDTO> findByCriteria(GranthiPortalPreferenceCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<GranthiPortalPreference> specification = createSpecification(criteria);
        return granthiPortalPreferenceRepository.findAll(specification, page).map(granthiPortalPreferenceMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(GranthiPortalPreferenceCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<GranthiPortalPreference> specification = createSpecification(criteria);
        return granthiPortalPreferenceRepository.count(specification);
    }

    /**
     * Function to convert {@link GranthiPortalPreferenceCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<GranthiPortalPreference> createSpecification(GranthiPortalPreferenceCriteria criteria) {
        Specification<GranthiPortalPreference> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), GranthiPortalPreference_.id),
                buildStringSpecification(criteria.getLoginEmail(), GranthiPortalPreference_.loginEmail),
                buildSpecification(criteria.getAllowEmailNotification(), GranthiPortalPreference_.allowEmailNotification),
                buildSpecification(criteria.getAllowSmsNotification(), GranthiPortalPreference_.allowSmsNotification),
                buildSpecification(criteria.getAllowWhatsappNotification(), GranthiPortalPreference_.allowWhatsappNotification),
                buildSpecification(criteria.getShowUpcomingPayments(), GranthiPortalPreference_.showUpcomingPayments),
                buildSpecification(criteria.getGranthiId(), root ->
                    root.join(GranthiPortalPreference_.granthi, JoinType.LEFT).get(GranthiSingh_.id)
                )
            );
        }
        return specification;
    }
}
