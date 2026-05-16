package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.PalkiDispatch;
import org.gnsg.v1.repository.PalkiDispatchRepository;
import org.gnsg.v1.service.dto.PalkiDispatchDTO;
import org.gnsg.v1.service.mapper.PalkiDispatchMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.PalkiDispatch}.
 */
@Service
@Transactional
public class PalkiDispatchService {

    private static final Logger LOG = LoggerFactory.getLogger(PalkiDispatchService.class);

    private final PalkiDispatchRepository palkiDispatchRepository;

    private final PalkiDispatchMapper palkiDispatchMapper;

    public PalkiDispatchService(PalkiDispatchRepository palkiDispatchRepository, PalkiDispatchMapper palkiDispatchMapper) {
        this.palkiDispatchRepository = palkiDispatchRepository;
        this.palkiDispatchMapper = palkiDispatchMapper;
    }

    /**
     * Save a palkiDispatch.
     *
     * @param palkiDispatchDTO the entity to save.
     * @return the persisted entity.
     */
    public PalkiDispatchDTO save(PalkiDispatchDTO palkiDispatchDTO) {
        LOG.debug("Request to save PalkiDispatch : {}", palkiDispatchDTO);
        PalkiDispatch palkiDispatch = palkiDispatchMapper.toEntity(palkiDispatchDTO);
        palkiDispatch = palkiDispatchRepository.save(palkiDispatch);
        return palkiDispatchMapper.toDto(palkiDispatch);
    }

    /**
     * Update a palkiDispatch.
     *
     * @param palkiDispatchDTO the entity to save.
     * @return the persisted entity.
     */
    public PalkiDispatchDTO update(PalkiDispatchDTO palkiDispatchDTO) {
        LOG.debug("Request to update PalkiDispatch : {}", palkiDispatchDTO);
        PalkiDispatch palkiDispatch = palkiDispatchMapper.toEntity(palkiDispatchDTO);
        palkiDispatch = palkiDispatchRepository.save(palkiDispatch);
        return palkiDispatchMapper.toDto(palkiDispatch);
    }

    /**
     * Partially update a palkiDispatch.
     *
     * @param palkiDispatchDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<PalkiDispatchDTO> partialUpdate(PalkiDispatchDTO palkiDispatchDTO) {
        LOG.debug("Request to partially update PalkiDispatch : {}", palkiDispatchDTO);

        return palkiDispatchRepository
            .findById(palkiDispatchDTO.getId())
            .map(existingPalkiDispatch -> {
                palkiDispatchMapper.partialUpdate(existingPalkiDispatch, palkiDispatchDTO);

                return existingPalkiDispatch;
            })
            .map(palkiDispatchRepository::save)
            .map(palkiDispatchMapper::toDto);
    }

    /**
     * Get all the palkiDispatches with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<PalkiDispatchDTO> findAllWithEagerRelationships(Pageable pageable) {
        return palkiDispatchRepository.findAllWithEagerRelationships(pageable).map(palkiDispatchMapper::toDto);
    }

    /**
     * Get one palkiDispatch by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<PalkiDispatchDTO> findOne(Long id) {
        LOG.debug("Request to get PalkiDispatch : {}", id);
        return palkiDispatchRepository.findOneWithEagerRelationships(id).map(palkiDispatchMapper::toDto);
    }

    /**
     * Delete the palkiDispatch by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete PalkiDispatch : {}", id);
        palkiDispatchRepository.deleteById(id);
    }
}
