package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.VolunteerDuty;
import org.gnsg.v1.repository.VolunteerDutyRepository;
import org.gnsg.v1.service.dto.VolunteerDutyDTO;
import org.gnsg.v1.service.mapper.VolunteerDutyMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.VolunteerDuty}.
 */
@Service
@Transactional
public class VolunteerDutyService {

    private static final Logger LOG = LoggerFactory.getLogger(VolunteerDutyService.class);

    private final VolunteerDutyRepository volunteerDutyRepository;

    private final VolunteerDutyMapper volunteerDutyMapper;

    public VolunteerDutyService(VolunteerDutyRepository volunteerDutyRepository, VolunteerDutyMapper volunteerDutyMapper) {
        this.volunteerDutyRepository = volunteerDutyRepository;
        this.volunteerDutyMapper = volunteerDutyMapper;
    }

    /**
     * Save a volunteerDuty.
     *
     * @param volunteerDutyDTO the entity to save.
     * @return the persisted entity.
     */
    public VolunteerDutyDTO save(VolunteerDutyDTO volunteerDutyDTO) {
        LOG.debug("Request to save VolunteerDuty : {}", volunteerDutyDTO);
        VolunteerDuty volunteerDuty = volunteerDutyMapper.toEntity(volunteerDutyDTO);
        volunteerDuty = volunteerDutyRepository.save(volunteerDuty);
        return volunteerDutyMapper.toDto(volunteerDuty);
    }

    /**
     * Update a volunteerDuty.
     *
     * @param volunteerDutyDTO the entity to save.
     * @return the persisted entity.
     */
    public VolunteerDutyDTO update(VolunteerDutyDTO volunteerDutyDTO) {
        LOG.debug("Request to update VolunteerDuty : {}", volunteerDutyDTO);
        VolunteerDuty volunteerDuty = volunteerDutyMapper.toEntity(volunteerDutyDTO);
        volunteerDuty = volunteerDutyRepository.save(volunteerDuty);
        return volunteerDutyMapper.toDto(volunteerDuty);
    }

    /**
     * Partially update a volunteerDuty.
     *
     * @param volunteerDutyDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<VolunteerDutyDTO> partialUpdate(VolunteerDutyDTO volunteerDutyDTO) {
        LOG.debug("Request to partially update VolunteerDuty : {}", volunteerDutyDTO);

        return volunteerDutyRepository
            .findById(volunteerDutyDTO.getId())
            .map(existingVolunteerDuty -> {
                volunteerDutyMapper.partialUpdate(existingVolunteerDuty, volunteerDutyDTO);

                return existingVolunteerDuty;
            })
            .map(volunteerDutyRepository::save)
            .map(volunteerDutyMapper::toDto);
    }

    /**
     * Get all the volunteerDuties with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<VolunteerDutyDTO> findAllWithEagerRelationships(Pageable pageable) {
        return volunteerDutyRepository.findAllWithEagerRelationships(pageable).map(volunteerDutyMapper::toDto);
    }

    /**
     * Get one volunteerDuty by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<VolunteerDutyDTO> findOne(Long id) {
        LOG.debug("Request to get VolunteerDuty : {}", id);
        return volunteerDutyRepository.findOneWithEagerRelationships(id).map(volunteerDutyMapper::toDto);
    }

    /**
     * Delete the volunteerDuty by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete VolunteerDuty : {}", id);
        volunteerDutyRepository.deleteById(id);
    }
}
