package org.gnsg.v1.service;

import jakarta.persistence.criteria.JoinType;
import java.util.List;
import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.CalendarEvent;
import org.gnsg.v1.repository.CalendarEventRepository;
import org.gnsg.v1.service.criteria.CalendarEventCriteria;
import org.gnsg.v1.service.dto.CalendarEventDTO;
import org.gnsg.v1.service.mapper.CalendarEventMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link CalendarEvent} entities in the database.
 * The main input is a {@link CalendarEventCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link CalendarEventDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class CalendarEventQueryService extends QueryService<CalendarEvent> {

    private static final Logger LOG = LoggerFactory.getLogger(CalendarEventQueryService.class);

    private final CalendarEventRepository calendarEventRepository;

    private final CalendarEventMapper calendarEventMapper;

    public CalendarEventQueryService(CalendarEventRepository calendarEventRepository, CalendarEventMapper calendarEventMapper) {
        this.calendarEventRepository = calendarEventRepository;
        this.calendarEventMapper = calendarEventMapper;
    }

    /**
     * Return a {@link List} of {@link CalendarEventDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<CalendarEventDTO> findByCriteria(CalendarEventCriteria criteria) {
        LOG.debug("find by criteria : {}", criteria);
        final Specification<CalendarEvent> specification = createSpecification(criteria);
        return calendarEventMapper.toDto(calendarEventRepository.findAll(specification));
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(CalendarEventCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<CalendarEvent> specification = createSpecification(criteria);
        return calendarEventRepository.count(specification);
    }

    /**
     * Function to convert {@link CalendarEventCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<CalendarEvent> createSpecification(CalendarEventCriteria criteria) {
        Specification<CalendarEvent> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), CalendarEvent_.id),
                buildSpecification(criteria.getEventType(), CalendarEvent_.eventType),
                buildStringSpecification(criteria.getReferenceType(), CalendarEvent_.referenceType),
                buildStringSpecification(criteria.getReferenceNo(), CalendarEvent_.referenceNo),
                buildStringSpecification(criteria.getTitle(), CalendarEvent_.title),
                buildRangeSpecification(criteria.getStartDateTime(), CalendarEvent_.startDateTime),
                buildRangeSpecification(criteria.getEndDateTime(), CalendarEvent_.endDateTime),
                buildSpecification(criteria.getAllDay(), CalendarEvent_.allDay),
                buildStringSpecification(criteria.getLocationText(), CalendarEvent_.locationText),
                buildStringSpecification(criteria.getStatus(), CalendarEvent_.status),
                buildStringSpecification(criteria.getColorCode(), CalendarEvent_.colorCode),
                buildRangeSpecification(criteria.getDisplayOrder(), CalendarEvent_.displayOrder),
                buildSpecification(criteria.getIsPrivate(), CalendarEvent_.isPrivate),
                buildSpecification(criteria.getVisibleToPublic(), CalendarEvent_.visibleToPublic),
                buildSpecification(criteria.getVisibleToGranthi(), CalendarEvent_.visibleToGranthi),
                buildRangeSpecification(criteria.getCreatedDate(), CalendarEvent_.createdDate),
                buildRangeSpecification(criteria.getLastModifiedDate(), CalendarEvent_.lastModifiedDate),
                buildSpecification(criteria.getBookingId(), root -> root.join(CalendarEvent_.booking, JoinType.LEFT).get(Booking_.id)),
                buildSpecification(criteria.getAnandKarajBookingId(), root ->
                    root.join(CalendarEvent_.anandKarajBooking, JoinType.LEFT).get(AnandKarajBooking_.id)
                ),
                buildSpecification(criteria.getRosterDutyId(), root ->
                    root.join(CalendarEvent_.rosterDuty, JoinType.LEFT).get(RosterDuty_.id)
                )
            );
        }
        return specification;
    }
}
