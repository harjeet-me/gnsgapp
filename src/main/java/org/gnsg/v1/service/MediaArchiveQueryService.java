package org.gnsg.v1.service;

import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.MediaArchive;
import org.gnsg.v1.repository.MediaArchiveRepository;
import org.gnsg.v1.service.criteria.MediaArchiveCriteria;
import org.gnsg.v1.service.dto.MediaArchiveDTO;
import org.gnsg.v1.service.mapper.MediaArchiveMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link MediaArchive} entities in the database.
 * The main input is a {@link MediaArchiveCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link MediaArchiveDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MediaArchiveQueryService extends QueryService<MediaArchive> {

    private static final Logger LOG = LoggerFactory.getLogger(MediaArchiveQueryService.class);

    private final MediaArchiveRepository mediaArchiveRepository;

    private final MediaArchiveMapper mediaArchiveMapper;

    public MediaArchiveQueryService(MediaArchiveRepository mediaArchiveRepository, MediaArchiveMapper mediaArchiveMapper) {
        this.mediaArchiveRepository = mediaArchiveRepository;
        this.mediaArchiveMapper = mediaArchiveMapper;
    }

    /**
     * Return a {@link Page} of {@link MediaArchiveDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MediaArchiveDTO> findByCriteria(MediaArchiveCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<MediaArchive> specification = createSpecification(criteria);
        return mediaArchiveRepository.findAll(specification, page).map(mediaArchiveMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MediaArchiveCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<MediaArchive> specification = createSpecification(criteria);
        return mediaArchiveRepository.count(specification);
    }

    /**
     * Function to convert {@link MediaArchiveCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<MediaArchive> createSpecification(MediaArchiveCriteria criteria) {
        Specification<MediaArchive> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), MediaArchive_.id),
                buildStringSpecification(criteria.getTitle(), MediaArchive_.title),
                buildSpecification(criteria.getUploadableMediaType(), MediaArchive_.uploadableMediaType),
                buildRangeSpecification(criteria.getMediaDate(), MediaArchive_.mediaDate),
                buildStringSpecification(criteria.getReferenceType(), MediaArchive_.referenceType),
                buildStringSpecification(criteria.getReferenceNo(), MediaArchive_.referenceNo),
                buildStringSpecification(criteria.getFileUrl(), MediaArchive_.fileUrl),
                buildStringSpecification(criteria.getThumbnailUrl(), MediaArchive_.thumbnailUrl),
                buildStringSpecification(criteria.getSpeakerOrJathaName(), MediaArchive_.speakerOrJathaName),
                buildStringSpecification(criteria.getTags(), MediaArchive_.tags),
                buildSpecification(criteria.getPublished(), MediaArchive_.published),
                buildRangeSpecification(criteria.getCreatedDate(), MediaArchive_.createdDate),
                buildStringSpecification(criteria.getCreatedBy(), MediaArchive_.createdBy)
            );
        }
        return specification;
    }
}
