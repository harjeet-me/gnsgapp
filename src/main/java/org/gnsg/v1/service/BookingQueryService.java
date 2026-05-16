package org.gnsg.v1.service;

import jakarta.persistence.criteria.JoinType;
import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.Booking;
import org.gnsg.v1.repository.BookingRepository;
import org.gnsg.v1.service.criteria.BookingCriteria;
import org.gnsg.v1.service.dto.BookingDTO;
import org.gnsg.v1.service.mapper.BookingMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Booking} entities in the database.
 * The main input is a {@link BookingCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link BookingDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class BookingQueryService extends QueryService<Booking> {

    private static final Logger LOG = LoggerFactory.getLogger(BookingQueryService.class);

    private final BookingRepository bookingRepository;

    private final BookingMapper bookingMapper;

    public BookingQueryService(BookingRepository bookingRepository, BookingMapper bookingMapper) {
        this.bookingRepository = bookingRepository;
        this.bookingMapper = bookingMapper;
    }

    /**
     * Return a {@link Page} of {@link BookingDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<BookingDTO> findByCriteria(BookingCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Booking> specification = createSpecification(criteria);
        return bookingRepository.findAll(specification, page).map(bookingMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(BookingCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Booking> specification = createSpecification(criteria);
        return bookingRepository.count(specification);
    }

    /**
     * Function to convert {@link BookingCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Booking> createSpecification(BookingCriteria criteria) {
        Specification<Booking> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), Booking_.id),
                buildStringSpecification(criteria.getReferenceNo(), Booking_.referenceNo),
                buildStringSpecification(criteria.getExternalRefNo(), Booking_.externalRefNo),
                buildSpecification(criteria.getCategory(), Booking_.category),
                buildStringSpecification(criteria.getTitle(), Booking_.title),
                buildStringSpecification(criteria.getRequesterName(), Booking_.requesterName),
                buildStringSpecification(criteria.getContactPerson(), Booking_.contactPerson),
                buildStringSpecification(criteria.getPhone(), Booking_.phone),
                buildStringSpecification(criteria.getEmail(), Booking_.email),
                buildRangeSpecification(criteria.getBookingDate(), Booking_.bookingDate),
                buildRangeSpecification(criteria.getStartTime(), Booking_.startTime),
                buildRangeSpecification(criteria.getEndTime(), Booking_.endTime),
                buildRangeSpecification(criteria.getDurationMinutes(), Booking_.durationMinutes),
                buildSpecification(criteria.getStatus(), Booking_.status),
                buildStringSpecification(criteria.getLocationText(), Booking_.locationText),
                buildRangeSpecification(criteria.getAmount(), Booking_.amount),
                buildRangeSpecification(criteria.getDepositPaid(), Booking_.depositPaid),
                buildRangeSpecification(criteria.getBalanceDue(), Booking_.balanceDue),
                buildStringSpecification(criteria.getPaymentStatus(), Booking_.paymentStatus),
                buildStringSpecification(criteria.getReceiptNo(), Booking_.receiptNo),
                buildStringSpecification(criteria.getSourceChannel(), Booking_.sourceChannel),
                buildRangeSpecification(criteria.getCreatedDate(), Booking_.createdDate),
                buildStringSpecification(criteria.getCreatedBy(), Booking_.createdBy),
                buildRangeSpecification(criteria.getLastModifiedDate(), Booking_.lastModifiedDate),
                buildStringSpecification(criteria.getLastModifiedBy(), Booking_.lastModifiedBy),
                buildSpecification(criteria.getArchived(), Booking_.archived),
                buildSpecification(criteria.getProgramDefinitionId(), root ->
                    root.join(Booking_.programDefinition, JoinType.LEFT).get(ProgramDefinition_.id)
                ),
                buildSpecification(criteria.getLocationId(), root -> root.join(Booking_.location, JoinType.LEFT).get(Location_.id)),
                buildSpecification(criteria.getAssignedGranthiId(), root ->
                    root.join(Booking_.assignedGranthi, JoinType.LEFT).get(GranthiSingh_.id)
                )
            );
        }
        return specification;
    }
}
