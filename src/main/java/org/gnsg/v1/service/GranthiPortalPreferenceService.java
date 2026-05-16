package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.GranthiPortalPreference;
import org.gnsg.v1.repository.GranthiPortalPreferenceRepository;
import org.gnsg.v1.service.dto.GranthiPortalPreferenceDTO;
import org.gnsg.v1.service.mapper.GranthiPortalPreferenceMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.GranthiPortalPreference}.
 */
@Service
@Transactional
public class GranthiPortalPreferenceService {

    private static final Logger LOG = LoggerFactory.getLogger(GranthiPortalPreferenceService.class);

    private final GranthiPortalPreferenceRepository granthiPortalPreferenceRepository;

    private final GranthiPortalPreferenceMapper granthiPortalPreferenceMapper;

    public GranthiPortalPreferenceService(
        GranthiPortalPreferenceRepository granthiPortalPreferenceRepository,
        GranthiPortalPreferenceMapper granthiPortalPreferenceMapper
    ) {
        this.granthiPortalPreferenceRepository = granthiPortalPreferenceRepository;
        this.granthiPortalPreferenceMapper = granthiPortalPreferenceMapper;
    }

    /**
     * Save a granthiPortalPreference.
     *
     * @param granthiPortalPreferenceDTO the entity to save.
     * @return the persisted entity.
     */
    public GranthiPortalPreferenceDTO save(GranthiPortalPreferenceDTO granthiPortalPreferenceDTO) {
        LOG.debug("Request to save GranthiPortalPreference : {}", granthiPortalPreferenceDTO);
        GranthiPortalPreference granthiPortalPreference = granthiPortalPreferenceMapper.toEntity(granthiPortalPreferenceDTO);
        granthiPortalPreference = granthiPortalPreferenceRepository.save(granthiPortalPreference);
        return granthiPortalPreferenceMapper.toDto(granthiPortalPreference);
    }

    /**
     * Update a granthiPortalPreference.
     *
     * @param granthiPortalPreferenceDTO the entity to save.
     * @return the persisted entity.
     */
    public GranthiPortalPreferenceDTO update(GranthiPortalPreferenceDTO granthiPortalPreferenceDTO) {
        LOG.debug("Request to update GranthiPortalPreference : {}", granthiPortalPreferenceDTO);
        GranthiPortalPreference granthiPortalPreference = granthiPortalPreferenceMapper.toEntity(granthiPortalPreferenceDTO);
        granthiPortalPreference = granthiPortalPreferenceRepository.save(granthiPortalPreference);
        return granthiPortalPreferenceMapper.toDto(granthiPortalPreference);
    }

    /**
     * Partially update a granthiPortalPreference.
     *
     * @param granthiPortalPreferenceDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<GranthiPortalPreferenceDTO> partialUpdate(GranthiPortalPreferenceDTO granthiPortalPreferenceDTO) {
        LOG.debug("Request to partially update GranthiPortalPreference : {}", granthiPortalPreferenceDTO);

        return granthiPortalPreferenceRepository
            .findById(granthiPortalPreferenceDTO.getId())
            .map(existingGranthiPortalPreference -> {
                granthiPortalPreferenceMapper.partialUpdate(existingGranthiPortalPreference, granthiPortalPreferenceDTO);

                return existingGranthiPortalPreference;
            })
            .map(granthiPortalPreferenceRepository::save)
            .map(granthiPortalPreferenceMapper::toDto);
    }

    /**
     * Get all the granthiPortalPreferences with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<GranthiPortalPreferenceDTO> findAllWithEagerRelationships(Pageable pageable) {
        return granthiPortalPreferenceRepository.findAllWithEagerRelationships(pageable).map(granthiPortalPreferenceMapper::toDto);
    }

    /**
     * Get one granthiPortalPreference by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<GranthiPortalPreferenceDTO> findOne(Long id) {
        LOG.debug("Request to get GranthiPortalPreference : {}", id);
        return granthiPortalPreferenceRepository.findOneWithEagerRelationships(id).map(granthiPortalPreferenceMapper::toDto);
    }

    /**
     * Delete the granthiPortalPreference by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete GranthiPortalPreference : {}", id);
        granthiPortalPreferenceRepository.deleteById(id);
    }
}
