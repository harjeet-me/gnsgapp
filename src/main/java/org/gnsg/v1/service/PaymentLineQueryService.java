package org.gnsg.v1.service;

import jakarta.persistence.criteria.JoinType;
import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.PaymentLine;
import org.gnsg.v1.repository.PaymentLineRepository;
import org.gnsg.v1.service.criteria.PaymentLineCriteria;
import org.gnsg.v1.service.dto.PaymentLineDTO;
import org.gnsg.v1.service.mapper.PaymentLineMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link PaymentLine} entities in the database.
 * The main input is a {@link PaymentLineCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link PaymentLineDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class PaymentLineQueryService extends QueryService<PaymentLine> {

    private static final Logger LOG = LoggerFactory.getLogger(PaymentLineQueryService.class);

    private final PaymentLineRepository paymentLineRepository;

    private final PaymentLineMapper paymentLineMapper;

    public PaymentLineQueryService(PaymentLineRepository paymentLineRepository, PaymentLineMapper paymentLineMapper) {
        this.paymentLineRepository = paymentLineRepository;
        this.paymentLineMapper = paymentLineMapper;
    }

    /**
     * Return a {@link Page} of {@link PaymentLineDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<PaymentLineDTO> findByCriteria(PaymentLineCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<PaymentLine> specification = createSpecification(criteria);
        return paymentLineRepository.findAll(specification, page).map(paymentLineMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(PaymentLineCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<PaymentLine> specification = createSpecification(criteria);
        return paymentLineRepository.count(specification);
    }

    /**
     * Function to convert {@link PaymentLineCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<PaymentLine> createSpecification(PaymentLineCriteria criteria) {
        Specification<PaymentLine> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), PaymentLine_.id),
                buildSpecification(criteria.getLineType(), PaymentLine_.lineType),
                buildRangeSpecification(criteria.getLineDate(), PaymentLine_.lineDate),
                buildStringSpecification(criteria.getDescription(), PaymentLine_.description),
                buildRangeSpecification(criteria.getQuantity(), PaymentLine_.quantity),
                buildRangeSpecification(criteria.getRate(), PaymentLine_.rate),
                buildRangeSpecification(criteria.getAmount(), PaymentLine_.amount),
                buildRangeSpecification(criteria.getTaxAmount(), PaymentLine_.taxAmount),
                buildRangeSpecification(criteria.getNetAmount(), PaymentLine_.netAmount),
                buildSpecification(criteria.getVisibleToGranthi(), PaymentLine_.visibleToGranthi),
                buildSpecification(criteria.getPaymentBatchId(), root ->
                    root.join(PaymentLine_.paymentBatch, JoinType.LEFT).get(PaymentBatch_.id)
                ),
                buildSpecification(criteria.getGranthiId(), root -> root.join(PaymentLine_.granthi, JoinType.LEFT).get(GranthiSingh_.id)),
                buildSpecification(criteria.getRosterDutyId(), root ->
                    root.join(PaymentLine_.rosterDuty, JoinType.LEFT).get(RosterDuty_.id)
                )
            );
        }
        return specification;
    }
}
