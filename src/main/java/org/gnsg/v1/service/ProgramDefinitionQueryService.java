package org.gnsg.v1.service;

import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.ProgramDefinition;
import org.gnsg.v1.repository.ProgramDefinitionRepository;
import org.gnsg.v1.service.criteria.ProgramDefinitionCriteria;
import org.gnsg.v1.service.dto.ProgramDefinitionDTO;
import org.gnsg.v1.service.mapper.ProgramDefinitionMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link ProgramDefinition} entities in the database.
 * The main input is a {@link ProgramDefinitionCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProgramDefinitionDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProgramDefinitionQueryService extends QueryService<ProgramDefinition> {

    private static final Logger LOG = LoggerFactory.getLogger(ProgramDefinitionQueryService.class);

    private final ProgramDefinitionRepository programDefinitionRepository;

    private final ProgramDefinitionMapper programDefinitionMapper;

    public ProgramDefinitionQueryService(
        ProgramDefinitionRepository programDefinitionRepository,
        ProgramDefinitionMapper programDefinitionMapper
    ) {
        this.programDefinitionRepository = programDefinitionRepository;
        this.programDefinitionMapper = programDefinitionMapper;
    }

    /**
     * Return a {@link Page} of {@link ProgramDefinitionDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProgramDefinitionDTO> findByCriteria(ProgramDefinitionCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ProgramDefinition> specification = createSpecification(criteria);
        return programDefinitionRepository.findAll(specification, page).map(programDefinitionMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProgramDefinitionCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ProgramDefinition> specification = createSpecification(criteria);
        return programDefinitionRepository.count(specification);
    }

    /**
     * Function to convert {@link ProgramDefinitionCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ProgramDefinition> createSpecification(ProgramDefinitionCriteria criteria) {
        Specification<ProgramDefinition> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), ProgramDefinition_.id),
                buildSpecification(criteria.getCategory(), ProgramDefinition_.category),
                buildStringSpecification(criteria.getNameEnglish(), ProgramDefinition_.nameEnglish),
                buildStringSpecification(criteria.getNamePunjabi(), ProgramDefinition_.namePunjabi),
                buildRangeSpecification(criteria.getDefaultDurationMinutes(), ProgramDefinition_.defaultDurationMinutes),
                buildRangeSpecification(criteria.getDefaultRate(), ProgramDefinition_.defaultRate),
                buildSpecification(criteria.getActive(), ProgramDefinition_.active)
            );
        }
        return specification;
    }
}
