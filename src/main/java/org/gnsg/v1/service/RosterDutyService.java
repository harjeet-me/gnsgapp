package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.RosterDuty;
import org.gnsg.v1.repository.RosterDutyRepository;
import org.gnsg.v1.service.dto.RosterDutyDTO;
import org.gnsg.v1.service.mapper.RosterDutyMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.RosterDuty}.
 */
@Service
@Transactional
public class RosterDutyService {

    private static final Logger LOG = LoggerFactory.getLogger(RosterDutyService.class);

    private final RosterDutyRepository rosterDutyRepository;

    private final RosterDutyMapper rosterDutyMapper;

    public RosterDutyService(RosterDutyRepository rosterDutyRepository, RosterDutyMapper rosterDutyMapper) {
        this.rosterDutyRepository = rosterDutyRepository;
        this.rosterDutyMapper = rosterDutyMapper;
    }

    /**
     * Save a rosterDuty.
     *
     * @param rosterDutyDTO the entity to save.
     * @return the persisted entity.
     */
    public RosterDutyDTO save(RosterDutyDTO rosterDutyDTO) {
        LOG.debug("Request to save RosterDuty : {}", rosterDutyDTO);
        RosterDuty rosterDuty = rosterDutyMapper.toEntity(rosterDutyDTO);
        rosterDuty = rosterDutyRepository.save(rosterDuty);
        return rosterDutyMapper.toDto(rosterDuty);
    }

    /**
     * Update a rosterDuty.
     *
     * @param rosterDutyDTO the entity to save.
     * @return the persisted entity.
     */
    public RosterDutyDTO update(RosterDutyDTO rosterDutyDTO) {
        LOG.debug("Request to update RosterDuty : {}", rosterDutyDTO);
        RosterDuty rosterDuty = rosterDutyMapper.toEntity(rosterDutyDTO);
        rosterDuty = rosterDutyRepository.save(rosterDuty);
        return rosterDutyMapper.toDto(rosterDuty);
    }

    /**
     * Partially update a rosterDuty.
     *
     * @param rosterDutyDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<RosterDutyDTO> partialUpdate(RosterDutyDTO rosterDutyDTO) {
        LOG.debug("Request to partially update RosterDuty : {}", rosterDutyDTO);

        return rosterDutyRepository
            .findById(rosterDutyDTO.getId())
            .map(existingRosterDuty -> {
                rosterDutyMapper.partialUpdate(existingRosterDuty, rosterDutyDTO);

                return existingRosterDuty;
            })
            .map(rosterDutyRepository::save)
            .map(rosterDutyMapper::toDto);
    }

    /**
     * Get all the rosterDuties with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<RosterDutyDTO> findAllWithEagerRelationships(Pageable pageable) {
        return rosterDutyRepository.findAllWithEagerRelationships(pageable).map(rosterDutyMapper::toDto);
    }

    /**
     * Get one rosterDuty by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<RosterDutyDTO> findOne(Long id) {
        LOG.debug("Request to get RosterDuty : {}", id);
        return rosterDutyRepository.findOneWithEagerRelationships(id).map(rosterDutyMapper::toDto);
    }

    /**
     * Delete the rosterDuty by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete RosterDuty : {}", id);
        rosterDutyRepository.deleteById(id);
    }
}
