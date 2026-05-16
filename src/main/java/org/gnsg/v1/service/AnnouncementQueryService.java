package org.gnsg.v1.service;

import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.Announcement;
import org.gnsg.v1.repository.AnnouncementRepository;
import org.gnsg.v1.service.criteria.AnnouncementCriteria;
import org.gnsg.v1.service.dto.AnnouncementDTO;
import org.gnsg.v1.service.mapper.AnnouncementMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Announcement} entities in the database.
 * The main input is a {@link AnnouncementCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link AnnouncementDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class AnnouncementQueryService extends QueryService<Announcement> {

    private static final Logger LOG = LoggerFactory.getLogger(AnnouncementQueryService.class);

    private final AnnouncementRepository announcementRepository;

    private final AnnouncementMapper announcementMapper;

    public AnnouncementQueryService(AnnouncementRepository announcementRepository, AnnouncementMapper announcementMapper) {
        this.announcementRepository = announcementRepository;
        this.announcementMapper = announcementMapper;
    }

    /**
     * Return a {@link Page} of {@link AnnouncementDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<AnnouncementDTO> findByCriteria(AnnouncementCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Announcement> specification = createSpecification(criteria);
        return announcementRepository.findAll(specification, page).map(announcementMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AnnouncementCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Announcement> specification = createSpecification(criteria);
        return announcementRepository.count(specification);
    }

    /**
     * Function to convert {@link AnnouncementCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Announcement> createSpecification(AnnouncementCriteria criteria) {
        Specification<Announcement> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), Announcement_.id),
                buildStringSpecification(criteria.getTitle(), Announcement_.title),
                buildStringSpecification(criteria.getLanguage(), Announcement_.language),
                buildRangeSpecification(criteria.getAnnouncementDate(), Announcement_.announcementDate),
                buildRangeSpecification(criteria.getPublishAt(), Announcement_.publishAt),
                buildRangeSpecification(criteria.getExpireAt(), Announcement_.expireAt),
                buildStringSpecification(criteria.getChannel(), Announcement_.channel),
                buildSpecification(criteria.getStatus(), Announcement_.status),
                buildStringSpecification(criteria.getReferenceType(), Announcement_.referenceType),
                buildStringSpecification(criteria.getReferenceNo(), Announcement_.referenceNo),
                buildRangeSpecification(criteria.getCreatedDate(), Announcement_.createdDate),
                buildStringSpecification(criteria.getCreatedBy(), Announcement_.createdBy)
            );
        }
        return specification;
    }
}
