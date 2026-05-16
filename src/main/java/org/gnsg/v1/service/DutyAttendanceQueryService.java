package org.gnsg.v1.service;

import jakarta.persistence.criteria.JoinType;
import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.DutyAttendance;
import org.gnsg.v1.repository.DutyAttendanceRepository;
import org.gnsg.v1.service.criteria.DutyAttendanceCriteria;
import org.gnsg.v1.service.dto.DutyAttendanceDTO;
import org.gnsg.v1.service.mapper.DutyAttendanceMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link DutyAttendance} entities in the database.
 * The main input is a {@link DutyAttendanceCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link DutyAttendanceDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class DutyAttendanceQueryService extends QueryService<DutyAttendance> {

    private static final Logger LOG = LoggerFactory.getLogger(DutyAttendanceQueryService.class);

    private final DutyAttendanceRepository dutyAttendanceRepository;

    private final DutyAttendanceMapper dutyAttendanceMapper;

    public DutyAttendanceQueryService(DutyAttendanceRepository dutyAttendanceRepository, DutyAttendanceMapper dutyAttendanceMapper) {
        this.dutyAttendanceRepository = dutyAttendanceRepository;
        this.dutyAttendanceMapper = dutyAttendanceMapper;
    }

    /**
     * Return a {@link Page} of {@link DutyAttendanceDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<DutyAttendanceDTO> findByCriteria(DutyAttendanceCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<DutyAttendance> specification = createSpecification(criteria);
        return dutyAttendanceRepository.findAll(specification, page).map(dutyAttendanceMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(DutyAttendanceCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<DutyAttendance> specification = createSpecification(criteria);
        return dutyAttendanceRepository.count(specification);
    }

    /**
     * Function to convert {@link DutyAttendanceCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<DutyAttendance> createSpecification(DutyAttendanceCriteria criteria) {
        Specification<DutyAttendance> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), DutyAttendance_.id),
                buildRangeSpecification(criteria.getAttendanceDate(), DutyAttendance_.attendanceDate),
                buildRangeSpecification(criteria.getCheckInTime(), DutyAttendance_.checkInTime),
                buildRangeSpecification(criteria.getCheckOutTime(), DutyAttendance_.checkOutTime),
                buildSpecification(criteria.getStatus(), DutyAttendance_.status),
                buildStringSpecification(criteria.getMarkedBy(), DutyAttendance_.markedBy),
                buildStringSpecification(criteria.getGpsLocation(), DutyAttendance_.gpsLocation),
                buildRangeSpecification(criteria.getCreatedDate(), DutyAttendance_.createdDate),
                buildStringSpecification(criteria.getCreatedBy(), DutyAttendance_.createdBy),
                buildSpecification(criteria.getRosterDutyId(), root ->
                    root.join(DutyAttendance_.rosterDuty, JoinType.LEFT).get(RosterDuty_.id)
                ),
                buildSpecification(criteria.getGranthiId(), root -> root.join(DutyAttendance_.granthi, JoinType.LEFT).get(GranthiSingh_.id))
            );
        }
        return specification;
    }
}
