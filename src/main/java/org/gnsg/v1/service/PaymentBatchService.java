package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.PaymentBatch;
import org.gnsg.v1.repository.PaymentBatchRepository;
import org.gnsg.v1.service.dto.PaymentBatchDTO;
import org.gnsg.v1.service.mapper.PaymentBatchMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.PaymentBatch}.
 */
@Service
@Transactional
public class PaymentBatchService {

    private static final Logger LOG = LoggerFactory.getLogger(PaymentBatchService.class);

    private final PaymentBatchRepository paymentBatchRepository;

    private final PaymentBatchMapper paymentBatchMapper;

    public PaymentBatchService(PaymentBatchRepository paymentBatchRepository, PaymentBatchMapper paymentBatchMapper) {
        this.paymentBatchRepository = paymentBatchRepository;
        this.paymentBatchMapper = paymentBatchMapper;
    }

    /**
     * Save a paymentBatch.
     *
     * @param paymentBatchDTO the entity to save.
     * @return the persisted entity.
     */
    public PaymentBatchDTO save(PaymentBatchDTO paymentBatchDTO) {
        LOG.debug("Request to save PaymentBatch : {}", paymentBatchDTO);
        PaymentBatch paymentBatch = paymentBatchMapper.toEntity(paymentBatchDTO);
        paymentBatch = paymentBatchRepository.save(paymentBatch);
        return paymentBatchMapper.toDto(paymentBatch);
    }

    /**
     * Update a paymentBatch.
     *
     * @param paymentBatchDTO the entity to save.
     * @return the persisted entity.
     */
    public PaymentBatchDTO update(PaymentBatchDTO paymentBatchDTO) {
        LOG.debug("Request to update PaymentBatch : {}", paymentBatchDTO);
        PaymentBatch paymentBatch = paymentBatchMapper.toEntity(paymentBatchDTO);
        paymentBatch = paymentBatchRepository.save(paymentBatch);
        return paymentBatchMapper.toDto(paymentBatch);
    }

    /**
     * Partially update a paymentBatch.
     *
     * @param paymentBatchDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<PaymentBatchDTO> partialUpdate(PaymentBatchDTO paymentBatchDTO) {
        LOG.debug("Request to partially update PaymentBatch : {}", paymentBatchDTO);

        return paymentBatchRepository
            .findById(paymentBatchDTO.getId())
            .map(existingPaymentBatch -> {
                paymentBatchMapper.partialUpdate(existingPaymentBatch, paymentBatchDTO);

                return existingPaymentBatch;
            })
            .map(paymentBatchRepository::save)
            .map(paymentBatchMapper::toDto);
    }

    /**
     * Get one paymentBatch by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<PaymentBatchDTO> findOne(Long id) {
        LOG.debug("Request to get PaymentBatch : {}", id);
        return paymentBatchRepository.findById(id).map(paymentBatchMapper::toDto);
    }

    /**
     * Delete the paymentBatch by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete PaymentBatch : {}", id);
        paymentBatchRepository.deleteById(id);
    }
}
