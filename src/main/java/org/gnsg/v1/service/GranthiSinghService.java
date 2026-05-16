package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.GranthiSingh;
import org.gnsg.v1.repository.GranthiSinghRepository;
import org.gnsg.v1.service.dto.GranthiSinghDTO;
import org.gnsg.v1.service.mapper.GranthiSinghMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.GranthiSingh}.
 */
@Service
@Transactional
public class GranthiSinghService {

    private static final Logger LOG = LoggerFactory.getLogger(GranthiSinghService.class);

    private final GranthiSinghRepository granthiSinghRepository;

    private final GranthiSinghMapper granthiSinghMapper;

    public GranthiSinghService(GranthiSinghRepository granthiSinghRepository, GranthiSinghMapper granthiSinghMapper) {
        this.granthiSinghRepository = granthiSinghRepository;
        this.granthiSinghMapper = granthiSinghMapper;
    }

    /**
     * Save a granthiSingh.
     *
     * @param granthiSinghDTO the entity to save.
     * @return the persisted entity.
     */
    public GranthiSinghDTO save(GranthiSinghDTO granthiSinghDTO) {
        LOG.debug("Request to save GranthiSingh : {}", granthiSinghDTO);
        GranthiSingh granthiSingh = granthiSinghMapper.toEntity(granthiSinghDTO);
        granthiSingh = granthiSinghRepository.save(granthiSingh);
        return granthiSinghMapper.toDto(granthiSingh);
    }

    /**
     * Update a granthiSingh.
     *
     * @param granthiSinghDTO the entity to save.
     * @return the persisted entity.
     */
    public GranthiSinghDTO update(GranthiSinghDTO granthiSinghDTO) {
        LOG.debug("Request to update GranthiSingh : {}", granthiSinghDTO);
        GranthiSingh granthiSingh = granthiSinghMapper.toEntity(granthiSinghDTO);
        granthiSingh = granthiSinghRepository.save(granthiSingh);
        return granthiSinghMapper.toDto(granthiSingh);
    }

    /**
     * Partially update a granthiSingh.
     *
     * @param granthiSinghDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<GranthiSinghDTO> partialUpdate(GranthiSinghDTO granthiSinghDTO) {
        LOG.debug("Request to partially update GranthiSingh : {}", granthiSinghDTO);

        return granthiSinghRepository
            .findById(granthiSinghDTO.getId())
            .map(existingGranthiSingh -> {
                granthiSinghMapper.partialUpdate(existingGranthiSingh, granthiSinghDTO);

                return existingGranthiSingh;
            })
            .map(granthiSinghRepository::save)
            .map(granthiSinghMapper::toDto);
    }

    /**
     * Get one granthiSingh by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<GranthiSinghDTO> findOne(Long id) {
        LOG.debug("Request to get GranthiSingh : {}", id);
        return granthiSinghRepository.findById(id).map(granthiSinghMapper::toDto);
    }

    /**
     * Delete the granthiSingh by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete GranthiSingh : {}", id);
        granthiSinghRepository.deleteById(id);
    }
}
