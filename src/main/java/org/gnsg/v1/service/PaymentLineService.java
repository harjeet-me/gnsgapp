package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.PaymentLine;
import org.gnsg.v1.repository.PaymentLineRepository;
import org.gnsg.v1.service.dto.PaymentLineDTO;
import org.gnsg.v1.service.mapper.PaymentLineMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.PaymentLine}.
 */
@Service
@Transactional
public class PaymentLineService {

    private static final Logger LOG = LoggerFactory.getLogger(PaymentLineService.class);

    private final PaymentLineRepository paymentLineRepository;

    private final PaymentLineMapper paymentLineMapper;

    public PaymentLineService(PaymentLineRepository paymentLineRepository, PaymentLineMapper paymentLineMapper) {
        this.paymentLineRepository = paymentLineRepository;
        this.paymentLineMapper = paymentLineMapper;
    }

    /**
     * Save a paymentLine.
     *
     * @param paymentLineDTO the entity to save.
     * @return the persisted entity.
     */
    public PaymentLineDTO save(PaymentLineDTO paymentLineDTO) {
        LOG.debug("Request to save PaymentLine : {}", paymentLineDTO);
        PaymentLine paymentLine = paymentLineMapper.toEntity(paymentLineDTO);
        paymentLine = paymentLineRepository.save(paymentLine);
        return paymentLineMapper.toDto(paymentLine);
    }

    /**
     * Update a paymentLine.
     *
     * @param paymentLineDTO the entity to save.
     * @return the persisted entity.
     */
    public PaymentLineDTO update(PaymentLineDTO paymentLineDTO) {
        LOG.debug("Request to update PaymentLine : {}", paymentLineDTO);
        PaymentLine paymentLine = paymentLineMapper.toEntity(paymentLineDTO);
        paymentLine = paymentLineRepository.save(paymentLine);
        return paymentLineMapper.toDto(paymentLine);
    }

    /**
     * Partially update a paymentLine.
     *
     * @param paymentLineDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<PaymentLineDTO> partialUpdate(PaymentLineDTO paymentLineDTO) {
        LOG.debug("Request to partially update PaymentLine : {}", paymentLineDTO);

        return paymentLineRepository
            .findById(paymentLineDTO.getId())
            .map(existingPaymentLine -> {
                paymentLineMapper.partialUpdate(existingPaymentLine, paymentLineDTO);

                return existingPaymentLine;
            })
            .map(paymentLineRepository::save)
            .map(paymentLineMapper::toDto);
    }

    /**
     * Get all the paymentLines with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<PaymentLineDTO> findAllWithEagerRelationships(Pageable pageable) {
        return paymentLineRepository.findAllWithEagerRelationships(pageable).map(paymentLineMapper::toDto);
    }

    /**
     * Get one paymentLine by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<PaymentLineDTO> findOne(Long id) {
        LOG.debug("Request to get PaymentLine : {}", id);
        return paymentLineRepository.findOneWithEagerRelationships(id).map(paymentLineMapper::toDto);
    }

    /**
     * Delete the paymentLine by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete PaymentLine : {}", id);
        paymentLineRepository.deleteById(id);
    }
}
