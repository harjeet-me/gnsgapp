package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.MessageLog;
import org.gnsg.v1.repository.MessageLogRepository;
import org.gnsg.v1.service.dto.MessageLogDTO;
import org.gnsg.v1.service.mapper.MessageLogMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.MessageLog}.
 */
@Service
@Transactional
public class MessageLogService {

    private static final Logger LOG = LoggerFactory.getLogger(MessageLogService.class);

    private final MessageLogRepository messageLogRepository;

    private final MessageLogMapper messageLogMapper;

    public MessageLogService(MessageLogRepository messageLogRepository, MessageLogMapper messageLogMapper) {
        this.messageLogRepository = messageLogRepository;
        this.messageLogMapper = messageLogMapper;
    }

    /**
     * Save a messageLog.
     *
     * @param messageLogDTO the entity to save.
     * @return the persisted entity.
     */
    public MessageLogDTO save(MessageLogDTO messageLogDTO) {
        LOG.debug("Request to save MessageLog : {}", messageLogDTO);
        MessageLog messageLog = messageLogMapper.toEntity(messageLogDTO);
        messageLog = messageLogRepository.save(messageLog);
        return messageLogMapper.toDto(messageLog);
    }

    /**
     * Update a messageLog.
     *
     * @param messageLogDTO the entity to save.
     * @return the persisted entity.
     */
    public MessageLogDTO update(MessageLogDTO messageLogDTO) {
        LOG.debug("Request to update MessageLog : {}", messageLogDTO);
        MessageLog messageLog = messageLogMapper.toEntity(messageLogDTO);
        messageLog = messageLogRepository.save(messageLog);
        return messageLogMapper.toDto(messageLog);
    }

    /**
     * Partially update a messageLog.
     *
     * @param messageLogDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<MessageLogDTO> partialUpdate(MessageLogDTO messageLogDTO) {
        LOG.debug("Request to partially update MessageLog : {}", messageLogDTO);

        return messageLogRepository
            .findById(messageLogDTO.getId())
            .map(existingMessageLog -> {
                messageLogMapper.partialUpdate(existingMessageLog, messageLogDTO);

                return existingMessageLog;
            })
            .map(messageLogRepository::save)
            .map(messageLogMapper::toDto);
    }

    /**
     * Get one messageLog by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<MessageLogDTO> findOne(Long id) {
        LOG.debug("Request to get MessageLog : {}", id);
        return messageLogRepository.findById(id).map(messageLogMapper::toDto);
    }

    /**
     * Delete the messageLog by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete MessageLog : {}", id);
        messageLogRepository.deleteById(id);
    }
}
