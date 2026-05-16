package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.MediaArchive;
import org.gnsg.v1.repository.MediaArchiveRepository;
import org.gnsg.v1.service.dto.MediaArchiveDTO;
import org.gnsg.v1.service.mapper.MediaArchiveMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.MediaArchive}.
 */
@Service
@Transactional
public class MediaArchiveService {

    private static final Logger LOG = LoggerFactory.getLogger(MediaArchiveService.class);

    private final MediaArchiveRepository mediaArchiveRepository;

    private final MediaArchiveMapper mediaArchiveMapper;

    public MediaArchiveService(MediaArchiveRepository mediaArchiveRepository, MediaArchiveMapper mediaArchiveMapper) {
        this.mediaArchiveRepository = mediaArchiveRepository;
        this.mediaArchiveMapper = mediaArchiveMapper;
    }

    /**
     * Save a mediaArchive.
     *
     * @param mediaArchiveDTO the entity to save.
     * @return the persisted entity.
     */
    public MediaArchiveDTO save(MediaArchiveDTO mediaArchiveDTO) {
        LOG.debug("Request to save MediaArchive : {}", mediaArchiveDTO);
        MediaArchive mediaArchive = mediaArchiveMapper.toEntity(mediaArchiveDTO);
        mediaArchive = mediaArchiveRepository.save(mediaArchive);
        return mediaArchiveMapper.toDto(mediaArchive);
    }

    /**
     * Update a mediaArchive.
     *
     * @param mediaArchiveDTO the entity to save.
     * @return the persisted entity.
     */
    public MediaArchiveDTO update(MediaArchiveDTO mediaArchiveDTO) {
        LOG.debug("Request to update MediaArchive : {}", mediaArchiveDTO);
        MediaArchive mediaArchive = mediaArchiveMapper.toEntity(mediaArchiveDTO);
        mediaArchive = mediaArchiveRepository.save(mediaArchive);
        return mediaArchiveMapper.toDto(mediaArchive);
    }

    /**
     * Partially update a mediaArchive.
     *
     * @param mediaArchiveDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<MediaArchiveDTO> partialUpdate(MediaArchiveDTO mediaArchiveDTO) {
        LOG.debug("Request to partially update MediaArchive : {}", mediaArchiveDTO);

        return mediaArchiveRepository
            .findById(mediaArchiveDTO.getId())
            .map(existingMediaArchive -> {
                mediaArchiveMapper.partialUpdate(existingMediaArchive, mediaArchiveDTO);

                return existingMediaArchive;
            })
            .map(mediaArchiveRepository::save)
            .map(mediaArchiveMapper::toDto);
    }

    /**
     * Get one mediaArchive by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<MediaArchiveDTO> findOne(Long id) {
        LOG.debug("Request to get MediaArchive : {}", id);
        return mediaArchiveRepository.findById(id).map(mediaArchiveMapper::toDto);
    }

    /**
     * Delete the mediaArchive by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete MediaArchive : {}", id);
        mediaArchiveRepository.deleteById(id);
    }
}
