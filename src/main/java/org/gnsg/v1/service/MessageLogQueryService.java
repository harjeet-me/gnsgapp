package org.gnsg.v1.service;

import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.MessageLog;
import org.gnsg.v1.repository.MessageLogRepository;
import org.gnsg.v1.service.criteria.MessageLogCriteria;
import org.gnsg.v1.service.dto.MessageLogDTO;
import org.gnsg.v1.service.mapper.MessageLogMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link MessageLog} entities in the database.
 * The main input is a {@link MessageLogCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link MessageLogDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MessageLogQueryService extends QueryService<MessageLog> {

    private static final Logger LOG = LoggerFactory.getLogger(MessageLogQueryService.class);

    private final MessageLogRepository messageLogRepository;

    private final MessageLogMapper messageLogMapper;

    public MessageLogQueryService(MessageLogRepository messageLogRepository, MessageLogMapper messageLogMapper) {
        this.messageLogRepository = messageLogRepository;
        this.messageLogMapper = messageLogMapper;
    }

    /**
     * Return a {@link Page} of {@link MessageLogDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MessageLogDTO> findByCriteria(MessageLogCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<MessageLog> specification = createSpecification(criteria);
        return messageLogRepository.findAll(specification, page).map(messageLogMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MessageLogCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<MessageLog> specification = createSpecification(criteria);
        return messageLogRepository.count(specification);
    }

    /**
     * Function to convert {@link MessageLogCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<MessageLog> createSpecification(MessageLogCriteria criteria) {
        Specification<MessageLog> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), MessageLog_.id),
                buildStringSpecification(criteria.getReferenceType(), MessageLog_.referenceType),
                buildStringSpecification(criteria.getReferenceNo(), MessageLog_.referenceNo),
                buildStringSpecification(criteria.getChannel(), MessageLog_.channel),
                buildStringSpecification(criteria.getRecipientName(), MessageLog_.recipientName),
                buildStringSpecification(criteria.getRecipientAddress(), MessageLog_.recipientAddress),
                buildStringSpecification(criteria.getSubject(), MessageLog_.subject),
                buildStringSpecification(criteria.getStatus(), MessageLog_.status),
                buildRangeSpecification(criteria.getSentAt(), MessageLog_.sentAt),
                buildRangeSpecification(criteria.getCreatedDate(), MessageLog_.createdDate),
                buildStringSpecification(criteria.getCreatedBy(), MessageLog_.createdBy)
            );
        }
        return specification;
    }
}
