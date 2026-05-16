package org.gnsg.v1.service;

import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.TaskChecklist;
import org.gnsg.v1.repository.TaskChecklistRepository;
import org.gnsg.v1.service.criteria.TaskChecklistCriteria;
import org.gnsg.v1.service.dto.TaskChecklistDTO;
import org.gnsg.v1.service.mapper.TaskChecklistMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link TaskChecklist} entities in the database.
 * The main input is a {@link TaskChecklistCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link TaskChecklistDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class TaskChecklistQueryService extends QueryService<TaskChecklist> {

    private static final Logger LOG = LoggerFactory.getLogger(TaskChecklistQueryService.class);

    private final TaskChecklistRepository taskChecklistRepository;

    private final TaskChecklistMapper taskChecklistMapper;

    public TaskChecklistQueryService(TaskChecklistRepository taskChecklistRepository, TaskChecklistMapper taskChecklistMapper) {
        this.taskChecklistRepository = taskChecklistRepository;
        this.taskChecklistMapper = taskChecklistMapper;
    }

    /**
     * Return a {@link Page} of {@link TaskChecklistDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<TaskChecklistDTO> findByCriteria(TaskChecklistCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<TaskChecklist> specification = createSpecification(criteria);
        return taskChecklistRepository.findAll(specification, page).map(taskChecklistMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(TaskChecklistCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<TaskChecklist> specification = createSpecification(criteria);
        return taskChecklistRepository.count(specification);
    }

    /**
     * Function to convert {@link TaskChecklistCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<TaskChecklist> createSpecification(TaskChecklistCriteria criteria) {
        Specification<TaskChecklist> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), TaskChecklist_.id),
                buildStringSpecification(criteria.getReferenceType(), TaskChecklist_.referenceType),
                buildStringSpecification(criteria.getReferenceNo(), TaskChecklist_.referenceNo),
                buildStringSpecification(criteria.getTaskName(), TaskChecklist_.taskName),
                buildStringSpecification(criteria.getTaskCategory(), TaskChecklist_.taskCategory),
                buildRangeSpecification(criteria.getDueDate(), TaskChecklist_.dueDate),
                buildStringSpecification(criteria.getDueTime(), TaskChecklist_.dueTime),
                buildStringSpecification(criteria.getAssignedTo(), TaskChecklist_.assignedTo),
                buildSpecification(criteria.getStatus(), TaskChecklist_.status),
                buildRangeSpecification(criteria.getCompletedAt(), TaskChecklist_.completedAt),
                buildStringSpecification(criteria.getCompletedBy(), TaskChecklist_.completedBy),
                buildRangeSpecification(criteria.getCreatedDate(), TaskChecklist_.createdDate),
                buildStringSpecification(criteria.getCreatedBy(), TaskChecklist_.createdBy)
            );
        }
        return specification;
    }
}
