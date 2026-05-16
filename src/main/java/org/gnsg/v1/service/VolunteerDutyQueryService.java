package org.gnsg.v1.service;

import jakarta.persistence.criteria.JoinType;
import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.VolunteerDuty;
import org.gnsg.v1.repository.VolunteerDutyRepository;
import org.gnsg.v1.service.criteria.VolunteerDutyCriteria;
import org.gnsg.v1.service.dto.VolunteerDutyDTO;
import org.gnsg.v1.service.mapper.VolunteerDutyMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link VolunteerDuty} entities in the database.
 * The main input is a {@link VolunteerDutyCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link VolunteerDutyDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class VolunteerDutyQueryService extends QueryService<VolunteerDuty> {

    private static final Logger LOG = LoggerFactory.getLogger(VolunteerDutyQueryService.class);

    private final VolunteerDutyRepository volunteerDutyRepository;

    private final VolunteerDutyMapper volunteerDutyMapper;

    public VolunteerDutyQueryService(VolunteerDutyRepository volunteerDutyRepository, VolunteerDutyMapper volunteerDutyMapper) {
        this.volunteerDutyRepository = volunteerDutyRepository;
        this.volunteerDutyMapper = volunteerDutyMapper;
    }

    /**
     * Return a {@link Page} of {@link VolunteerDutyDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<VolunteerDutyDTO> findByCriteria(VolunteerDutyCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<VolunteerDuty> specification = createSpecification(criteria);
        return volunteerDutyRepository.findAll(specification, page).map(volunteerDutyMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(VolunteerDutyCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<VolunteerDuty> specification = createSpecification(criteria);
        return volunteerDutyRepository.count(specification);
    }

    /**
     * Function to convert {@link VolunteerDutyCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<VolunteerDuty> createSpecification(VolunteerDutyCriteria criteria) {
        Specification<VolunteerDuty> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), VolunteerDuty_.id),
                buildRangeSpecification(criteria.getDutyDate(), VolunteerDuty_.dutyDate),
                buildRangeSpecification(criteria.getStartTime(), VolunteerDuty_.startTime),
                buildRangeSpecification(criteria.getEndTime(), VolunteerDuty_.endTime),
                buildStringSpecification(criteria.getVolunteerName(), VolunteerDuty_.volunteerName),
                buildStringSpecification(criteria.getPhone(), VolunteerDuty_.phone),
                buildStringSpecification(criteria.getEmail(), VolunteerDuty_.email),
                buildStringSpecification(criteria.getDutyName(), VolunteerDuty_.dutyName),
                buildStringSpecification(criteria.getDutyArea(), VolunteerDuty_.dutyArea),
                buildSpecification(criteria.getStatus(), VolunteerDuty_.status),
                buildRangeSpecification(criteria.getCreatedDate(), VolunteerDuty_.createdDate),
                buildStringSpecification(criteria.getCreatedBy(), VolunteerDuty_.createdBy),
                buildSpecification(criteria.getBookingId(), root -> root.join(VolunteerDuty_.booking, JoinType.LEFT).get(Booking_.id)),
                buildSpecification(criteria.getAnandKarajBookingId(), root ->
                    root.join(VolunteerDuty_.anandKarajBooking, JoinType.LEFT).get(AnandKarajBooking_.id)
                )
            );
        }
        return specification;
    }
}
