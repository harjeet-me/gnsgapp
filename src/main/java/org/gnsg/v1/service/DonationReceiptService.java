package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.DonationReceipt;
import org.gnsg.v1.repository.DonationReceiptRepository;
import org.gnsg.v1.service.dto.DonationReceiptDTO;
import org.gnsg.v1.service.mapper.DonationReceiptMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.DonationReceipt}.
 */
@Service
@Transactional
public class DonationReceiptService {

    private static final Logger LOG = LoggerFactory.getLogger(DonationReceiptService.class);

    private final DonationReceiptRepository donationReceiptRepository;

    private final DonationReceiptMapper donationReceiptMapper;

    public DonationReceiptService(DonationReceiptRepository donationReceiptRepository, DonationReceiptMapper donationReceiptMapper) {
        this.donationReceiptRepository = donationReceiptRepository;
        this.donationReceiptMapper = donationReceiptMapper;
    }

    /**
     * Save a donationReceipt.
     *
     * @param donationReceiptDTO the entity to save.
     * @return the persisted entity.
     */
    public DonationReceiptDTO save(DonationReceiptDTO donationReceiptDTO) {
        LOG.debug("Request to save DonationReceipt : {}", donationReceiptDTO);
        DonationReceipt donationReceipt = donationReceiptMapper.toEntity(donationReceiptDTO);
        donationReceipt = donationReceiptRepository.save(donationReceipt);
        return donationReceiptMapper.toDto(donationReceipt);
    }

    /**
     * Update a donationReceipt.
     *
     * @param donationReceiptDTO the entity to save.
     * @return the persisted entity.
     */
    public DonationReceiptDTO update(DonationReceiptDTO donationReceiptDTO) {
        LOG.debug("Request to update DonationReceipt : {}", donationReceiptDTO);
        DonationReceipt donationReceipt = donationReceiptMapper.toEntity(donationReceiptDTO);
        donationReceipt = donationReceiptRepository.save(donationReceipt);
        return donationReceiptMapper.toDto(donationReceipt);
    }

    /**
     * Partially update a donationReceipt.
     *
     * @param donationReceiptDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<DonationReceiptDTO> partialUpdate(DonationReceiptDTO donationReceiptDTO) {
        LOG.debug("Request to partially update DonationReceipt : {}", donationReceiptDTO);

        return donationReceiptRepository
            .findById(donationReceiptDTO.getId())
            .map(existingDonationReceipt -> {
                donationReceiptMapper.partialUpdate(existingDonationReceipt, donationReceiptDTO);

                return existingDonationReceipt;
            })
            .map(donationReceiptRepository::save)
            .map(donationReceiptMapper::toDto);
    }

    /**
     * Get one donationReceipt by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<DonationReceiptDTO> findOne(Long id) {
        LOG.debug("Request to get DonationReceipt : {}", id);
        return donationReceiptRepository.findById(id).map(donationReceiptMapper::toDto);
    }

    /**
     * Delete the donationReceipt by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete DonationReceipt : {}", id);
        donationReceiptRepository.deleteById(id);
    }
}
