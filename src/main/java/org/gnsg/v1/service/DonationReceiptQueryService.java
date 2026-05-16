package org.gnsg.v1.service;

import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.DonationReceipt;
import org.gnsg.v1.repository.DonationReceiptRepository;
import org.gnsg.v1.service.criteria.DonationReceiptCriteria;
import org.gnsg.v1.service.dto.DonationReceiptDTO;
import org.gnsg.v1.service.mapper.DonationReceiptMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link DonationReceipt} entities in the database.
 * The main input is a {@link DonationReceiptCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link DonationReceiptDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class DonationReceiptQueryService extends QueryService<DonationReceipt> {

    private static final Logger LOG = LoggerFactory.getLogger(DonationReceiptQueryService.class);

    private final DonationReceiptRepository donationReceiptRepository;

    private final DonationReceiptMapper donationReceiptMapper;

    public DonationReceiptQueryService(DonationReceiptRepository donationReceiptRepository, DonationReceiptMapper donationReceiptMapper) {
        this.donationReceiptRepository = donationReceiptRepository;
        this.donationReceiptMapper = donationReceiptMapper;
    }

    /**
     * Return a {@link Page} of {@link DonationReceiptDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<DonationReceiptDTO> findByCriteria(DonationReceiptCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<DonationReceipt> specification = createSpecification(criteria);
        return donationReceiptRepository.findAll(specification, page).map(donationReceiptMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(DonationReceiptCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<DonationReceipt> specification = createSpecification(criteria);
        return donationReceiptRepository.count(specification);
    }

    /**
     * Function to convert {@link DonationReceiptCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<DonationReceipt> createSpecification(DonationReceiptCriteria criteria) {
        Specification<DonationReceipt> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), DonationReceipt_.id),
                buildStringSpecification(criteria.getReceiptNo(), DonationReceipt_.receiptNo),
                buildStringSpecification(criteria.getDonorName(), DonationReceipt_.donorName),
                buildStringSpecification(criteria.getDonorPhone(), DonationReceipt_.donorPhone),
                buildStringSpecification(criteria.getDonorEmail(), DonationReceipt_.donorEmail),
                buildRangeSpecification(criteria.getDonationDate(), DonationReceipt_.donationDate),
                buildRangeSpecification(criteria.getAmount(), DonationReceipt_.amount),
                buildStringSpecification(criteria.getDonationCategory(), DonationReceipt_.donationCategory),
                buildStringSpecification(criteria.getPaymentMethod(), DonationReceipt_.paymentMethod),
                buildStringSpecification(criteria.getReferenceType(), DonationReceipt_.referenceType),
                buildStringSpecification(criteria.getReferenceNo(), DonationReceipt_.referenceNo),
                buildSpecification(criteria.getStatus(), DonationReceipt_.status),
                buildRangeSpecification(criteria.getEmailedAt(), DonationReceipt_.emailedAt),
                buildStringSpecification(criteria.getIssuedBy(), DonationReceipt_.issuedBy),
                buildRangeSpecification(criteria.getCreatedDate(), DonationReceipt_.createdDate),
                buildStringSpecification(criteria.getCreatedBy(), DonationReceipt_.createdBy)
            );
        }
        return specification;
    }
}
