package org.gnsg.v1.service;

import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.PaymentBatch;
import org.gnsg.v1.repository.PaymentBatchRepository;
import org.gnsg.v1.service.criteria.PaymentBatchCriteria;
import org.gnsg.v1.service.dto.PaymentBatchDTO;
import org.gnsg.v1.service.mapper.PaymentBatchMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link PaymentBatch} entities in the database.
 * The main input is a {@link PaymentBatchCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link PaymentBatchDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class PaymentBatchQueryService extends QueryService<PaymentBatch> {

    private static final Logger LOG = LoggerFactory.getLogger(PaymentBatchQueryService.class);

    private final PaymentBatchRepository paymentBatchRepository;

    private final PaymentBatchMapper paymentBatchMapper;

    public PaymentBatchQueryService(PaymentBatchRepository paymentBatchRepository, PaymentBatchMapper paymentBatchMapper) {
        this.paymentBatchRepository = paymentBatchRepository;
        this.paymentBatchMapper = paymentBatchMapper;
    }

    /**
     * Return a {@link Page} of {@link PaymentBatchDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<PaymentBatchDTO> findByCriteria(PaymentBatchCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<PaymentBatch> specification = createSpecification(criteria);
        return paymentBatchRepository.findAll(specification, page).map(paymentBatchMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(PaymentBatchCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<PaymentBatch> specification = createSpecification(criteria);
        return paymentBatchRepository.count(specification);
    }

    /**
     * Function to convert {@link PaymentBatchCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<PaymentBatch> createSpecification(PaymentBatchCriteria criteria) {
        Specification<PaymentBatch> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), PaymentBatch_.id),
                buildStringSpecification(criteria.getBatchNo(), PaymentBatch_.batchNo),
                buildRangeSpecification(criteria.getPeriodStartDate(), PaymentBatch_.periodStartDate),
                buildRangeSpecification(criteria.getPeriodEndDate(), PaymentBatch_.periodEndDate),
                buildRangeSpecification(criteria.getTotalLines(), PaymentBatch_.totalLines),
                buildRangeSpecification(criteria.getTotalDuties(), PaymentBatch_.totalDuties),
                buildRangeSpecification(criteria.getTotalAmount(), PaymentBatch_.totalAmount),
                buildSpecification(criteria.getStatus(), PaymentBatch_.status),
                buildStringSpecification(criteria.getApprovedBy(), PaymentBatch_.approvedBy),
                buildRangeSpecification(criteria.getApprovedDate(), PaymentBatch_.approvedDate),
                buildRangeSpecification(criteria.getPaidDate(), PaymentBatch_.paidDate),
                buildStringSpecification(criteria.getPaymentMethod(), PaymentBatch_.paymentMethod),
                buildRangeSpecification(criteria.getCreatedDate(), PaymentBatch_.createdDate),
                buildStringSpecification(criteria.getCreatedBy(), PaymentBatch_.createdBy),
                buildRangeSpecification(criteria.getLastModifiedDate(), PaymentBatch_.lastModifiedDate),
                buildStringSpecification(criteria.getLastModifiedBy(), PaymentBatch_.lastModifiedBy),
                buildSpecification(criteria.getArchived(), PaymentBatch_.archived)
            );
        }
        return specification;
    }
}
