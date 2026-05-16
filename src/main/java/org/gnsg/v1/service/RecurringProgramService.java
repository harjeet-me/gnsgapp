package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.RecurringProgram;
import org.gnsg.v1.repository.RecurringProgramRepository;
import org.gnsg.v1.service.dto.RecurringProgramDTO;
import org.gnsg.v1.service.mapper.RecurringProgramMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.RecurringProgram}.
 */
@Service
@Transactional
public class RecurringProgramService {

    private static final Logger LOG = LoggerFactory.getLogger(RecurringProgramService.class);

    private final RecurringProgramRepository recurringProgramRepository;

    private final RecurringProgramMapper recurringProgramMapper;

    public RecurringProgramService(RecurringProgramRepository recurringProgramRepository, RecurringProgramMapper recurringProgramMapper) {
        this.recurringProgramRepository = recurringProgramRepository;
        this.recurringProgramMapper = recurringProgramMapper;
    }

    /**
     * Save a recurringProgram.
     *
     * @param recurringProgramDTO the entity to save.
     * @return the persisted entity.
     */
    public RecurringProgramDTO save(RecurringProgramDTO recurringProgramDTO) {
        LOG.debug("Request to save RecurringProgram : {}", recurringProgramDTO);
        RecurringProgram recurringProgram = recurringProgramMapper.toEntity(recurringProgramDTO);
        recurringProgram = recurringProgramRepository.save(recurringProgram);
        return recurringProgramMapper.toDto(recurringProgram);
    }

    /**
     * Update a recurringProgram.
     *
     * @param recurringProgramDTO the entity to save.
     * @return the persisted entity.
     */
    public RecurringProgramDTO update(RecurringProgramDTO recurringProgramDTO) {
        LOG.debug("Request to update RecurringProgram : {}", recurringProgramDTO);
        RecurringProgram recurringProgram = recurringProgramMapper.toEntity(recurringProgramDTO);
        recurringProgram = recurringProgramRepository.save(recurringProgram);
        return recurringProgramMapper.toDto(recurringProgram);
    }

    /**
     * Partially update a recurringProgram.
     *
     * @param recurringProgramDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<RecurringProgramDTO> partialUpdate(RecurringProgramDTO recurringProgramDTO) {
        LOG.debug("Request to partially update RecurringProgram : {}", recurringProgramDTO);

        return recurringProgramRepository
            .findById(recurringProgramDTO.getId())
            .map(existingRecurringProgram -> {
                recurringProgramMapper.partialUpdate(existingRecurringProgram, recurringProgramDTO);

                return existingRecurringProgram;
            })
            .map(recurringProgramRepository::save)
            .map(recurringProgramMapper::toDto);
    }

    /**
     * Get all the recurringPrograms with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<RecurringProgramDTO> findAllWithEagerRelationships(Pageable pageable) {
        return recurringProgramRepository.findAllWithEagerRelationships(pageable).map(recurringProgramMapper::toDto);
    }

    /**
     * Get one recurringProgram by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<RecurringProgramDTO> findOne(Long id) {
        LOG.debug("Request to get RecurringProgram : {}", id);
        return recurringProgramRepository.findOneWithEagerRelationships(id).map(recurringProgramMapper::toDto);
    }

    /**
     * Delete the recurringProgram by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete RecurringProgram : {}", id);
        recurringProgramRepository.deleteById(id);
    }
}
