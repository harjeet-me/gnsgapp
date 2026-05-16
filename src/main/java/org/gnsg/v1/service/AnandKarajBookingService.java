package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.AnandKarajBooking;
import org.gnsg.v1.repository.AnandKarajBookingRepository;
import org.gnsg.v1.service.dto.AnandKarajBookingDTO;
import org.gnsg.v1.service.mapper.AnandKarajBookingMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.AnandKarajBooking}.
 */
@Service
@Transactional
public class AnandKarajBookingService {

    private static final Logger LOG = LoggerFactory.getLogger(AnandKarajBookingService.class);

    private final AnandKarajBookingRepository anandKarajBookingRepository;

    private final AnandKarajBookingMapper anandKarajBookingMapper;

    public AnandKarajBookingService(
        AnandKarajBookingRepository anandKarajBookingRepository,
        AnandKarajBookingMapper anandKarajBookingMapper
    ) {
        this.anandKarajBookingRepository = anandKarajBookingRepository;
        this.anandKarajBookingMapper = anandKarajBookingMapper;
    }

    /**
     * Save a anandKarajBooking.
     *
     * @param anandKarajBookingDTO the entity to save.
     * @return the persisted entity.
     */
    public AnandKarajBookingDTO save(AnandKarajBookingDTO anandKarajBookingDTO) {
        LOG.debug("Request to save AnandKarajBooking : {}", anandKarajBookingDTO);
        AnandKarajBooking anandKarajBooking = anandKarajBookingMapper.toEntity(anandKarajBookingDTO);
        anandKarajBooking = anandKarajBookingRepository.save(anandKarajBooking);
        return anandKarajBookingMapper.toDto(anandKarajBooking);
    }

    /**
     * Update a anandKarajBooking.
     *
     * @param anandKarajBookingDTO the entity to save.
     * @return the persisted entity.
     */
    public AnandKarajBookingDTO update(AnandKarajBookingDTO anandKarajBookingDTO) {
        LOG.debug("Request to update AnandKarajBooking : {}", anandKarajBookingDTO);
        AnandKarajBooking anandKarajBooking = anandKarajBookingMapper.toEntity(anandKarajBookingDTO);
        anandKarajBooking = anandKarajBookingRepository.save(anandKarajBooking);
        return anandKarajBookingMapper.toDto(anandKarajBooking);
    }

    /**
     * Partially update a anandKarajBooking.
     *
     * @param anandKarajBookingDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AnandKarajBookingDTO> partialUpdate(AnandKarajBookingDTO anandKarajBookingDTO) {
        LOG.debug("Request to partially update AnandKarajBooking : {}", anandKarajBookingDTO);

        return anandKarajBookingRepository
            .findById(anandKarajBookingDTO.getId())
            .map(existingAnandKarajBooking -> {
                anandKarajBookingMapper.partialUpdate(existingAnandKarajBooking, anandKarajBookingDTO);

                return existingAnandKarajBooking;
            })
            .map(anandKarajBookingRepository::save)
            .map(anandKarajBookingMapper::toDto);
    }

    /**
     * Get all the anandKarajBookings with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<AnandKarajBookingDTO> findAllWithEagerRelationships(Pageable pageable) {
        return anandKarajBookingRepository.findAllWithEagerRelationships(pageable).map(anandKarajBookingMapper::toDto);
    }

    /**
     * Get one anandKarajBooking by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AnandKarajBookingDTO> findOne(Long id) {
        LOG.debug("Request to get AnandKarajBooking : {}", id);
        return anandKarajBookingRepository.findOneWithEagerRelationships(id).map(anandKarajBookingMapper::toDto);
    }

    /**
     * Delete the anandKarajBooking by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete AnandKarajBooking : {}", id);
        anandKarajBookingRepository.deleteById(id);
    }
}
