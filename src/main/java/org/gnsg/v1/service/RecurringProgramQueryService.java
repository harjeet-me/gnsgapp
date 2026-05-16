package org.gnsg.v1.service;

import jakarta.persistence.criteria.JoinType;
import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.RecurringProgram;
import org.gnsg.v1.repository.RecurringProgramRepository;
import org.gnsg.v1.service.criteria.RecurringProgramCriteria;
import org.gnsg.v1.service.dto.RecurringProgramDTO;
import org.gnsg.v1.service.mapper.RecurringProgramMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link RecurringProgram} entities in the database.
 * The main input is a {@link RecurringProgramCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link RecurringProgramDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class RecurringProgramQueryService extends QueryService<RecurringProgram> {

    private static final Logger LOG = LoggerFactory.getLogger(RecurringProgramQueryService.class);

    private final RecurringProgramRepository recurringProgramRepository;

    private final RecurringProgramMapper recurringProgramMapper;

    public RecurringProgramQueryService(
        RecurringProgramRepository recurringProgramRepository,
        RecurringProgramMapper recurringProgramMapper
    ) {
        this.recurringProgramRepository = recurringProgramRepository;
        this.recurringProgramMapper = recurringProgramMapper;
    }

    /**
     * Return a {@link Page} of {@link RecurringProgramDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<RecurringProgramDTO> findByCriteria(RecurringProgramCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<RecurringProgram> specification = createSpecification(criteria);
        return recurringProgramRepository.findAll(specification, page).map(recurringProgramMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(RecurringProgramCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<RecurringProgram> specification = createSpecification(criteria);
        return recurringProgramRepository.count(specification);
    }

    /**
     * Function to convert {@link RecurringProgramCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<RecurringProgram> createSpecification(RecurringProgramCriteria criteria) {
        Specification<RecurringProgram> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), RecurringProgram_.id),
                buildStringSpecification(criteria.getName(), RecurringProgram_.name),
                buildSpecification(criteria.getCategory(), RecurringProgram_.category),
                buildSpecification(criteria.getFrequency(), RecurringProgram_.frequency),
                buildRangeSpecification(criteria.getStartDate(), RecurringProgram_.startDate),
                buildRangeSpecification(criteria.getEndDate(), RecurringProgram_.endDate),
                buildStringSpecification(criteria.getStartTime(), RecurringProgram_.startTime),
                buildStringSpecification(criteria.getEndTime(), RecurringProgram_.endTime),
                buildStringSpecification(criteria.getLocationText(), RecurringProgram_.locationText),
                buildSpecification(criteria.getAutoCreateBooking(), RecurringProgram_.autoCreateBooking),
                buildRangeSpecification(criteria.getNextRunDate(), RecurringProgram_.nextRunDate),
                buildSpecification(criteria.getActive(), RecurringProgram_.active),
                buildRangeSpecification(criteria.getCreatedDate(), RecurringProgram_.createdDate),
                buildStringSpecification(criteria.getCreatedBy(), RecurringProgram_.createdBy),
                buildSpecification(criteria.getProgramDefinitionId(), root ->
                    root.join(RecurringProgram_.programDefinition, JoinType.LEFT).get(ProgramDefinition_.id)
                ),
                buildSpecification(criteria.getLocationId(), root -> root.join(RecurringProgram_.location, JoinType.LEFT).get(Location_.id))
            );
        }
        return specification;
    }
}
