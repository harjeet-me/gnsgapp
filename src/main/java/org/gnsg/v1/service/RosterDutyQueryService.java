package org.gnsg.v1.service;

import jakarta.persistence.criteria.JoinType;
import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.RosterDuty;
import org.gnsg.v1.repository.RosterDutyRepository;
import org.gnsg.v1.service.criteria.RosterDutyCriteria;
import org.gnsg.v1.service.dto.RosterDutyDTO;
import org.gnsg.v1.service.mapper.RosterDutyMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link RosterDuty} entities in the database.
 * The main input is a {@link RosterDutyCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link RosterDutyDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class RosterDutyQueryService extends QueryService<RosterDuty> {

    private static final Logger LOG = LoggerFactory.getLogger(RosterDutyQueryService.class);

    private final RosterDutyRepository rosterDutyRepository;

    private final RosterDutyMapper rosterDutyMapper;

    public RosterDutyQueryService(RosterDutyRepository rosterDutyRepository, RosterDutyMapper rosterDutyMapper) {
        this.rosterDutyRepository = rosterDutyRepository;
        this.rosterDutyMapper = rosterDutyMapper;
    }

    /**
     * Return a {@link Page} of {@link RosterDutyDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<RosterDutyDTO> findByCriteria(RosterDutyCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<RosterDuty> specification = createSpecification(criteria);
        return rosterDutyRepository.findAll(specification, page).map(rosterDutyMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(RosterDutyCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<RosterDuty> specification = createSpecification(criteria);
        return rosterDutyRepository.count(specification);
    }

    /**
     * Function to convert {@link RosterDutyCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<RosterDuty> createSpecification(RosterDutyCriteria criteria) {
        Specification<RosterDuty> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), RosterDuty_.id),
                buildRangeSpecification(criteria.getDutyDate(), RosterDuty_.dutyDate),
                buildRangeSpecification(criteria.getStartTime(), RosterDuty_.startTime),
                buildRangeSpecification(criteria.getEndTime(), RosterDuty_.endTime),
                buildStringSpecification(criteria.getDutyName(), RosterDuty_.dutyName),
                buildSpecification(criteria.getDutyCategory(), RosterDuty_.dutyCategory),
                buildStringSpecification(criteria.getLocationText(), RosterDuty_.locationText),
                buildSpecification(criteria.getStatus(), RosterDuty_.status),
                buildSpecification(criteria.getAttendanceStatus(), RosterDuty_.attendanceStatus),
                buildRangeSpecification(criteria.getAssignedAt(), RosterDuty_.assignedAt),
                buildRangeSpecification(criteria.getRespondedAt(), RosterDuty_.respondedAt),
                buildStringSpecification(criteria.getDeclineReason(), RosterDuty_.declineReason),
                buildRangeSpecification(criteria.getRateAmount(), RosterDuty_.rateAmount),
                buildRangeSpecification(criteria.getCalculatedAmount(), RosterDuty_.calculatedAmount),
                buildSpecification(criteria.getPaymentEligible(), RosterDuty_.paymentEligible),
                buildSpecification(criteria.getPaymentGenerated(), RosterDuty_.paymentGenerated),
                buildRangeSpecification(criteria.getCreatedDate(), RosterDuty_.createdDate),
                buildStringSpecification(criteria.getCreatedBy(), RosterDuty_.createdBy),
                buildRangeSpecification(criteria.getLastModifiedDate(), RosterDuty_.lastModifiedDate),
                buildStringSpecification(criteria.getLastModifiedBy(), RosterDuty_.lastModifiedBy),
                buildSpecification(criteria.getArchived(), RosterDuty_.archived),
                buildSpecification(criteria.getAssignedGranthiId(), root ->
                    root.join(RosterDuty_.assignedGranthi, JoinType.LEFT).get(GranthiSingh_.id)
                ),
                buildSpecification(criteria.getBookingId(), root -> root.join(RosterDuty_.booking, JoinType.LEFT).get(Booking_.id)),
                buildSpecification(criteria.getAnandKarajBookingId(), root ->
                    root.join(RosterDuty_.anandKarajBooking, JoinType.LEFT).get(AnandKarajBooking_.id)
                )
            );
        }
        return specification;
    }
}
