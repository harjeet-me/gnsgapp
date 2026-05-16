package org.gnsg.v1.service;

import jakarta.persistence.criteria.JoinType;
import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.PalkiDispatch;
import org.gnsg.v1.repository.PalkiDispatchRepository;
import org.gnsg.v1.service.criteria.PalkiDispatchCriteria;
import org.gnsg.v1.service.dto.PalkiDispatchDTO;
import org.gnsg.v1.service.mapper.PalkiDispatchMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link PalkiDispatch} entities in the database.
 * The main input is a {@link PalkiDispatchCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link PalkiDispatchDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class PalkiDispatchQueryService extends QueryService<PalkiDispatch> {

    private static final Logger LOG = LoggerFactory.getLogger(PalkiDispatchQueryService.class);

    private final PalkiDispatchRepository palkiDispatchRepository;

    private final PalkiDispatchMapper palkiDispatchMapper;

    public PalkiDispatchQueryService(PalkiDispatchRepository palkiDispatchRepository, PalkiDispatchMapper palkiDispatchMapper) {
        this.palkiDispatchRepository = palkiDispatchRepository;
        this.palkiDispatchMapper = palkiDispatchMapper;
    }

    /**
     * Return a {@link Page} of {@link PalkiDispatchDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<PalkiDispatchDTO> findByCriteria(PalkiDispatchCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<PalkiDispatch> specification = createSpecification(criteria);
        return palkiDispatchRepository.findAll(specification, page).map(palkiDispatchMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(PalkiDispatchCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<PalkiDispatch> specification = createSpecification(criteria);
        return palkiDispatchRepository.count(specification);
    }

    /**
     * Function to convert {@link PalkiDispatchCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<PalkiDispatch> createSpecification(PalkiDispatchCriteria criteria) {
        Specification<PalkiDispatch> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), PalkiDispatch_.id),
                buildStringSpecification(criteria.getDispatchNo(), PalkiDispatch_.dispatchNo),
                buildRangeSpecification(criteria.getDispatchDate(), PalkiDispatch_.dispatchDate),
                buildRangeSpecification(criteria.getPickupTime(), PalkiDispatch_.pickupTime),
                buildRangeSpecification(criteria.getReturnTime(), PalkiDispatch_.returnTime),
                buildSpecification(criteria.getStatus(), PalkiDispatch_.status),
                buildStringSpecification(criteria.getRequesterName(), PalkiDispatch_.requesterName),
                buildStringSpecification(criteria.getPhone(), PalkiDispatch_.phone),
                buildStringSpecification(criteria.getTransportType(), PalkiDispatch_.transportType),
                buildStringSpecification(criteria.getVehicleNo(), PalkiDispatch_.vehicleNo),
                buildStringSpecification(criteria.getDriverName(), PalkiDispatch_.driverName),
                buildStringSpecification(criteria.getDriverPhone(), PalkiDispatch_.driverPhone),
                buildStringSpecification(criteria.getDispatchedBy(), PalkiDispatch_.dispatchedBy),
                buildStringSpecification(criteria.getReceivedBy(), PalkiDispatch_.receivedBy),
                buildStringSpecification(criteria.getReturnedReceivedBy(), PalkiDispatch_.returnedReceivedBy),
                buildRangeSpecification(criteria.getRumaleCount(), PalkiDispatch_.rumaleCount),
                buildRangeSpecification(criteria.getSecurityDeposit(), PalkiDispatch_.securityDeposit),
                buildRangeSpecification(criteria.getDamageCharge(), PalkiDispatch_.damageCharge),
                buildRangeSpecification(criteria.getCreatedDate(), PalkiDispatch_.createdDate),
                buildStringSpecification(criteria.getCreatedBy(), PalkiDispatch_.createdBy),
                buildSpecification(criteria.getBookingId(), root -> root.join(PalkiDispatch_.booking, JoinType.LEFT).get(Booking_.id))
            );
        }
        return specification;
    }
}
