package org.gnsg.v1.service;

import jakarta.persistence.criteria.JoinType;
import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.AnandKarajBooking;
import org.gnsg.v1.repository.AnandKarajBookingRepository;
import org.gnsg.v1.service.criteria.AnandKarajBookingCriteria;
import org.gnsg.v1.service.dto.AnandKarajBookingDTO;
import org.gnsg.v1.service.mapper.AnandKarajBookingMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link AnandKarajBooking} entities in the database.
 * The main input is a {@link AnandKarajBookingCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link AnandKarajBookingDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class AnandKarajBookingQueryService extends QueryService<AnandKarajBooking> {

    private static final Logger LOG = LoggerFactory.getLogger(AnandKarajBookingQueryService.class);

    private final AnandKarajBookingRepository anandKarajBookingRepository;

    private final AnandKarajBookingMapper anandKarajBookingMapper;

    public AnandKarajBookingQueryService(
        AnandKarajBookingRepository anandKarajBookingRepository,
        AnandKarajBookingMapper anandKarajBookingMapper
    ) {
        this.anandKarajBookingRepository = anandKarajBookingRepository;
        this.anandKarajBookingMapper = anandKarajBookingMapper;
    }

    /**
     * Return a {@link Page} of {@link AnandKarajBookingDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<AnandKarajBookingDTO> findByCriteria(AnandKarajBookingCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<AnandKarajBooking> specification = createSpecification(criteria);
        return anandKarajBookingRepository.findAll(specification, page).map(anandKarajBookingMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AnandKarajBookingCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<AnandKarajBooking> specification = createSpecification(criteria);
        return anandKarajBookingRepository.count(specification);
    }

    /**
     * Function to convert {@link AnandKarajBookingCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<AnandKarajBooking> createSpecification(AnandKarajBookingCriteria criteria) {
        Specification<AnandKarajBooking> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), AnandKarajBooking_.id),
                buildStringSpecification(criteria.getReferenceNo(), AnandKarajBooking_.referenceNo),
                buildStringSpecification(criteria.getExternalRefNo(), AnandKarajBooking_.externalRefNo),
                buildStringSpecification(criteria.getTitle(), AnandKarajBooking_.title),
                buildRangeSpecification(criteria.getAnandKarajDate(), AnandKarajBooking_.anandKarajDate),
                buildRangeSpecification(criteria.getStartTime(), AnandKarajBooking_.startTime),
                buildRangeSpecification(criteria.getEndTime(), AnandKarajBooking_.endTime),
                buildRangeSpecification(criteria.getDurationMinutes(), AnandKarajBooking_.durationMinutes),
                buildSpecification(criteria.getStatus(), AnandKarajBooking_.status),
                buildStringSpecification(criteria.getContactPerson(), AnandKarajBooking_.contactPerson),
                buildStringSpecification(criteria.getPhone(), AnandKarajBooking_.phone),
                buildStringSpecification(criteria.getEmail(), AnandKarajBooking_.email),
                buildStringSpecification(criteria.getLocationText(), AnandKarajBooking_.locationText),
                buildStringSpecification(criteria.getGroomName(), AnandKarajBooking_.groomName),
                buildStringSpecification(criteria.getGroomFatherName(), AnandKarajBooking_.groomFatherName),
                buildStringSpecification(criteria.getGroomMotherName(), AnandKarajBooking_.groomMotherName),
                buildStringSpecification(criteria.getBrideName(), AnandKarajBooking_.brideName),
                buildStringSpecification(criteria.getBrideFatherName(), AnandKarajBooking_.brideFatherName),
                buildStringSpecification(criteria.getBrideMotherName(), AnandKarajBooking_.brideMotherName),
                buildRangeSpecification(criteria.getAmount(), AnandKarajBooking_.amount),
                buildRangeSpecification(criteria.getDepositPaid(), AnandKarajBooking_.depositPaid),
                buildRangeSpecification(criteria.getBalanceDue(), AnandKarajBooking_.balanceDue),
                buildStringSpecification(criteria.getPaymentStatus(), AnandKarajBooking_.paymentStatus),
                buildStringSpecification(criteria.getReceiptNo(), AnandKarajBooking_.receiptNo),
                buildStringSpecification(criteria.getSourceChannel(), AnandKarajBooking_.sourceChannel),
                buildRangeSpecification(criteria.getCreatedDate(), AnandKarajBooking_.createdDate),
                buildStringSpecification(criteria.getCreatedBy(), AnandKarajBooking_.createdBy),
                buildRangeSpecification(criteria.getLastModifiedDate(), AnandKarajBooking_.lastModifiedDate),
                buildStringSpecification(criteria.getLastModifiedBy(), AnandKarajBooking_.lastModifiedBy),
                buildSpecification(criteria.getArchived(), AnandKarajBooking_.archived),
                buildSpecification(criteria.getLocationId(), root ->
                    root.join(AnandKarajBooking_.location, JoinType.LEFT).get(Location_.id)
                ),
                buildSpecification(criteria.getAssignedGranthiId(), root ->
                    root.join(AnandKarajBooking_.assignedGranthi, JoinType.LEFT).get(GranthiSingh_.id)
                )
            );
        }
        return specification;
    }
}
