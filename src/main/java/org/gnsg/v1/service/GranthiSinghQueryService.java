package org.gnsg.v1.service;

import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.GranthiSingh;
import org.gnsg.v1.repository.GranthiSinghRepository;
import org.gnsg.v1.service.criteria.GranthiSinghCriteria;
import org.gnsg.v1.service.dto.GranthiSinghDTO;
import org.gnsg.v1.service.mapper.GranthiSinghMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link GranthiSingh} entities in the database.
 * The main input is a {@link GranthiSinghCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link GranthiSinghDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class GranthiSinghQueryService extends QueryService<GranthiSingh> {

    private static final Logger LOG = LoggerFactory.getLogger(GranthiSinghQueryService.class);

    private final GranthiSinghRepository granthiSinghRepository;

    private final GranthiSinghMapper granthiSinghMapper;

    public GranthiSinghQueryService(GranthiSinghRepository granthiSinghRepository, GranthiSinghMapper granthiSinghMapper) {
        this.granthiSinghRepository = granthiSinghRepository;
        this.granthiSinghMapper = granthiSinghMapper;
    }

    /**
     * Return a {@link Page} of {@link GranthiSinghDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<GranthiSinghDTO> findByCriteria(GranthiSinghCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<GranthiSingh> specification = createSpecification(criteria);
        return granthiSinghRepository.findAll(specification, page).map(granthiSinghMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(GranthiSinghCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<GranthiSingh> specification = createSpecification(criteria);
        return granthiSinghRepository.count(specification);
    }

    /**
     * Function to convert {@link GranthiSinghCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<GranthiSingh> createSpecification(GranthiSinghCriteria criteria) {
        Specification<GranthiSingh> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), GranthiSingh_.id),
                buildSpecification(criteria.getGranthiType(), GranthiSingh_.granthiType),
                buildStringSpecification(criteria.getEmployeeNo(), GranthiSingh_.employeeNo),
                buildStringSpecification(criteria.getFullName(), GranthiSingh_.fullName),
                buildStringSpecification(criteria.getDisplayName(), GranthiSingh_.displayName),
                buildStringSpecification(criteria.getPhone(), GranthiSingh_.phone),
                buildStringSpecification(criteria.getEmail(), GranthiSingh_.email),
                buildStringSpecification(criteria.getEmergencyContactName(), GranthiSingh_.emergencyContactName),
                buildStringSpecification(criteria.getEmergencyContactPhone(), GranthiSingh_.emergencyContactPhone),
                buildRangeSpecification(criteria.getDefaultHourlyRate(), GranthiSingh_.defaultHourlyRate),
                buildRangeSpecification(criteria.getDefaultProgramRate(), GranthiSingh_.defaultProgramRate),
                buildStringSpecification(criteria.getPaymentMethod(), GranthiSingh_.paymentMethod),
                buildStringSpecification(criteria.getBankOrPaymentNote(), GranthiSingh_.bankOrPaymentNote),
                buildSpecification(criteria.getStatus(), GranthiSingh_.status),
                buildRangeSpecification(criteria.getCreatedDate(), GranthiSingh_.createdDate),
                buildStringSpecification(criteria.getCreatedBy(), GranthiSingh_.createdBy),
                buildRangeSpecification(criteria.getLastModifiedDate(), GranthiSingh_.lastModifiedDate),
                buildStringSpecification(criteria.getLastModifiedBy(), GranthiSingh_.lastModifiedBy)
            );
        }
        return specification;
    }
}
