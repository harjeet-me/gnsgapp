package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.AutomationJobLog;
import org.gnsg.v1.repository.AutomationJobLogRepository;
import org.gnsg.v1.service.dto.AutomationJobLogDTO;
import org.gnsg.v1.service.mapper.AutomationJobLogMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.AutomationJobLog}.
 */
@Service
@Transactional
public class AutomationJobLogService {

    private static final Logger LOG = LoggerFactory.getLogger(AutomationJobLogService.class);

    private final AutomationJobLogRepository automationJobLogRepository;

    private final AutomationJobLogMapper automationJobLogMapper;

    public AutomationJobLogService(AutomationJobLogRepository automationJobLogRepository, AutomationJobLogMapper automationJobLogMapper) {
        this.automationJobLogRepository = automationJobLogRepository;
        this.automationJobLogMapper = automationJobLogMapper;
    }

    /**
     * Save a automationJobLog.
     *
     * @param automationJobLogDTO the entity to save.
     * @return the persisted entity.
     */
    public AutomationJobLogDTO save(AutomationJobLogDTO automationJobLogDTO) {
        LOG.debug("Request to save AutomationJobLog : {}", automationJobLogDTO);
        AutomationJobLog automationJobLog = automationJobLogMapper.toEntity(automationJobLogDTO);
        automationJobLog = automationJobLogRepository.save(automationJobLog);
        return automationJobLogMapper.toDto(automationJobLog);
    }

    /**
     * Update a automationJobLog.
     *
     * @param automationJobLogDTO the entity to save.
     * @return the persisted entity.
     */
    public AutomationJobLogDTO update(AutomationJobLogDTO automationJobLogDTO) {
        LOG.debug("Request to update AutomationJobLog : {}", automationJobLogDTO);
        AutomationJobLog automationJobLog = automationJobLogMapper.toEntity(automationJobLogDTO);
        automationJobLog = automationJobLogRepository.save(automationJobLog);
        return automationJobLogMapper.toDto(automationJobLog);
    }

    /**
     * Partially update a automationJobLog.
     *
     * @param automationJobLogDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AutomationJobLogDTO> partialUpdate(AutomationJobLogDTO automationJobLogDTO) {
        LOG.debug("Request to partially update AutomationJobLog : {}", automationJobLogDTO);

        return automationJobLogRepository
            .findById(automationJobLogDTO.getId())
            .map(existingAutomationJobLog -> {
                automationJobLogMapper.partialUpdate(existingAutomationJobLog, automationJobLogDTO);

                return existingAutomationJobLog;
            })
            .map(automationJobLogRepository::save)
            .map(automationJobLogMapper::toDto);
    }

    /**
     * Get one automationJobLog by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AutomationJobLogDTO> findOne(Long id) {
        LOG.debug("Request to get AutomationJobLog : {}", id);
        return automationJobLogRepository.findById(id).map(automationJobLogMapper::toDto);
    }

    /**
     * Delete the automationJobLog by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete AutomationJobLog : {}", id);
        automationJobLogRepository.deleteById(id);
    }
}
