package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.ProgramDefinition;
import org.gnsg.v1.repository.ProgramDefinitionRepository;
import org.gnsg.v1.service.dto.ProgramDefinitionDTO;
import org.gnsg.v1.service.mapper.ProgramDefinitionMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.ProgramDefinition}.
 */
@Service
@Transactional
public class ProgramDefinitionService {

    private static final Logger LOG = LoggerFactory.getLogger(ProgramDefinitionService.class);

    private final ProgramDefinitionRepository programDefinitionRepository;

    private final ProgramDefinitionMapper programDefinitionMapper;

    public ProgramDefinitionService(
        ProgramDefinitionRepository programDefinitionRepository,
        ProgramDefinitionMapper programDefinitionMapper
    ) {
        this.programDefinitionRepository = programDefinitionRepository;
        this.programDefinitionMapper = programDefinitionMapper;
    }

    /**
     * Save a programDefinition.
     *
     * @param programDefinitionDTO the entity to save.
     * @return the persisted entity.
     */
    public ProgramDefinitionDTO save(ProgramDefinitionDTO programDefinitionDTO) {
        LOG.debug("Request to save ProgramDefinition : {}", programDefinitionDTO);
        ProgramDefinition programDefinition = programDefinitionMapper.toEntity(programDefinitionDTO);
        programDefinition = programDefinitionRepository.save(programDefinition);
        return programDefinitionMapper.toDto(programDefinition);
    }

    /**
     * Update a programDefinition.
     *
     * @param programDefinitionDTO the entity to save.
     * @return the persisted entity.
     */
    public ProgramDefinitionDTO update(ProgramDefinitionDTO programDefinitionDTO) {
        LOG.debug("Request to update ProgramDefinition : {}", programDefinitionDTO);
        ProgramDefinition programDefinition = programDefinitionMapper.toEntity(programDefinitionDTO);
        programDefinition = programDefinitionRepository.save(programDefinition);
        return programDefinitionMapper.toDto(programDefinition);
    }

    /**
     * Partially update a programDefinition.
     *
     * @param programDefinitionDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<ProgramDefinitionDTO> partialUpdate(ProgramDefinitionDTO programDefinitionDTO) {
        LOG.debug("Request to partially update ProgramDefinition : {}", programDefinitionDTO);

        return programDefinitionRepository
            .findById(programDefinitionDTO.getId())
            .map(existingProgramDefinition -> {
                programDefinitionMapper.partialUpdate(existingProgramDefinition, programDefinitionDTO);

                return existingProgramDefinition;
            })
            .map(programDefinitionRepository::save)
            .map(programDefinitionMapper::toDto);
    }

    /**
     * Get one programDefinition by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ProgramDefinitionDTO> findOne(Long id) {
        LOG.debug("Request to get ProgramDefinition : {}", id);
        return programDefinitionRepository.findById(id).map(programDefinitionMapper::toDto);
    }

    /**
     * Delete the programDefinition by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete ProgramDefinition : {}", id);
        programDefinitionRepository.deleteById(id);
    }
}
