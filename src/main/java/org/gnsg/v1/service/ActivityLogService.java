package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.ActivityLog;
import org.gnsg.v1.repository.ActivityLogRepository;
import org.gnsg.v1.service.dto.ActivityLogDTO;
import org.gnsg.v1.service.mapper.ActivityLogMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.ActivityLog}.
 */
@Service
@Transactional
public class ActivityLogService {

    private static final Logger LOG = LoggerFactory.getLogger(ActivityLogService.class);

    private final ActivityLogRepository activityLogRepository;

    private final ActivityLogMapper activityLogMapper;

    public ActivityLogService(ActivityLogRepository activityLogRepository, ActivityLogMapper activityLogMapper) {
        this.activityLogRepository = activityLogRepository;
        this.activityLogMapper = activityLogMapper;
    }

    /**
     * Save a activityLog.
     *
     * @param activityLogDTO the entity to save.
     * @return the persisted entity.
     */
    public ActivityLogDTO save(ActivityLogDTO activityLogDTO) {
        LOG.debug("Request to save ActivityLog : {}", activityLogDTO);
        ActivityLog activityLog = activityLogMapper.toEntity(activityLogDTO);
        activityLog = activityLogRepository.save(activityLog);
        return activityLogMapper.toDto(activityLog);
    }

    /**
     * Update a activityLog.
     *
     * @param activityLogDTO the entity to save.
     * @return the persisted entity.
     */
    public ActivityLogDTO update(ActivityLogDTO activityLogDTO) {
        LOG.debug("Request to update ActivityLog : {}", activityLogDTO);
        ActivityLog activityLog = activityLogMapper.toEntity(activityLogDTO);
        activityLog = activityLogRepository.save(activityLog);
        return activityLogMapper.toDto(activityLog);
    }

    /**
     * Partially update a activityLog.
     *
     * @param activityLogDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<ActivityLogDTO> partialUpdate(ActivityLogDTO activityLogDTO) {
        LOG.debug("Request to partially update ActivityLog : {}", activityLogDTO);

        return activityLogRepository
            .findById(activityLogDTO.getId())
            .map(existingActivityLog -> {
                activityLogMapper.partialUpdate(existingActivityLog, activityLogDTO);

                return existingActivityLog;
            })
            .map(activityLogRepository::save)
            .map(activityLogMapper::toDto);
    }

    /**
     * Get one activityLog by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ActivityLogDTO> findOne(Long id) {
        LOG.debug("Request to get ActivityLog : {}", id);
        return activityLogRepository.findById(id).map(activityLogMapper::toDto);
    }

    /**
     * Delete the activityLog by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete ActivityLog : {}", id);
        activityLogRepository.deleteById(id);
    }
}
