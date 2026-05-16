package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.TaskChecklist;
import org.gnsg.v1.repository.TaskChecklistRepository;
import org.gnsg.v1.service.dto.TaskChecklistDTO;
import org.gnsg.v1.service.mapper.TaskChecklistMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.TaskChecklist}.
 */
@Service
@Transactional
public class TaskChecklistService {

    private static final Logger LOG = LoggerFactory.getLogger(TaskChecklistService.class);

    private final TaskChecklistRepository taskChecklistRepository;

    private final TaskChecklistMapper taskChecklistMapper;

    public TaskChecklistService(TaskChecklistRepository taskChecklistRepository, TaskChecklistMapper taskChecklistMapper) {
        this.taskChecklistRepository = taskChecklistRepository;
        this.taskChecklistMapper = taskChecklistMapper;
    }

    /**
     * Save a taskChecklist.
     *
     * @param taskChecklistDTO the entity to save.
     * @return the persisted entity.
     */
    public TaskChecklistDTO save(TaskChecklistDTO taskChecklistDTO) {
        LOG.debug("Request to save TaskChecklist : {}", taskChecklistDTO);
        TaskChecklist taskChecklist = taskChecklistMapper.toEntity(taskChecklistDTO);
        taskChecklist = taskChecklistRepository.save(taskChecklist);
        return taskChecklistMapper.toDto(taskChecklist);
    }

    /**
     * Update a taskChecklist.
     *
     * @param taskChecklistDTO the entity to save.
     * @return the persisted entity.
     */
    public TaskChecklistDTO update(TaskChecklistDTO taskChecklistDTO) {
        LOG.debug("Request to update TaskChecklist : {}", taskChecklistDTO);
        TaskChecklist taskChecklist = taskChecklistMapper.toEntity(taskChecklistDTO);
        taskChecklist = taskChecklistRepository.save(taskChecklist);
        return taskChecklistMapper.toDto(taskChecklist);
    }

    /**
     * Partially update a taskChecklist.
     *
     * @param taskChecklistDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TaskChecklistDTO> partialUpdate(TaskChecklistDTO taskChecklistDTO) {
        LOG.debug("Request to partially update TaskChecklist : {}", taskChecklistDTO);

        return taskChecklistRepository
            .findById(taskChecklistDTO.getId())
            .map(existingTaskChecklist -> {
                taskChecklistMapper.partialUpdate(existingTaskChecklist, taskChecklistDTO);

                return existingTaskChecklist;
            })
            .map(taskChecklistRepository::save)
            .map(taskChecklistMapper::toDto);
    }

    /**
     * Get one taskChecklist by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TaskChecklistDTO> findOne(Long id) {
        LOG.debug("Request to get TaskChecklist : {}", id);
        return taskChecklistRepository.findById(id).map(taskChecklistMapper::toDto);
    }

    /**
     * Delete the taskChecklist by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete TaskChecklist : {}", id);
        taskChecklistRepository.deleteById(id);
    }
}
