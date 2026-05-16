package org.gnsg.v1.service;

import java.util.List;
import org.gnsg.v1.domain.*; // for static metamodels
import org.gnsg.v1.domain.CalendarViewSetting;
import org.gnsg.v1.repository.CalendarViewSettingRepository;
import org.gnsg.v1.service.criteria.CalendarViewSettingCriteria;
import org.gnsg.v1.service.dto.CalendarViewSettingDTO;
import org.gnsg.v1.service.mapper.CalendarViewSettingMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link CalendarViewSetting} entities in the database.
 * The main input is a {@link CalendarViewSettingCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link CalendarViewSettingDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class CalendarViewSettingQueryService extends QueryService<CalendarViewSetting> {

    private static final Logger LOG = LoggerFactory.getLogger(CalendarViewSettingQueryService.class);

    private final CalendarViewSettingRepository calendarViewSettingRepository;

    private final CalendarViewSettingMapper calendarViewSettingMapper;

    public CalendarViewSettingQueryService(
        CalendarViewSettingRepository calendarViewSettingRepository,
        CalendarViewSettingMapper calendarViewSettingMapper
    ) {
        this.calendarViewSettingRepository = calendarViewSettingRepository;
        this.calendarViewSettingMapper = calendarViewSettingMapper;
    }

    /**
     * Return a {@link List} of {@link CalendarViewSettingDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<CalendarViewSettingDTO> findByCriteria(CalendarViewSettingCriteria criteria) {
        LOG.debug("find by criteria : {}", criteria);
        final Specification<CalendarViewSetting> specification = createSpecification(criteria);
        return calendarViewSettingMapper.toDto(calendarViewSettingRepository.findAll(specification));
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(CalendarViewSettingCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<CalendarViewSetting> specification = createSpecification(criteria);
        return calendarViewSettingRepository.count(specification);
    }

    /**
     * Function to convert {@link CalendarViewSettingCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<CalendarViewSetting> createSpecification(CalendarViewSettingCriteria criteria) {
        Specification<CalendarViewSetting> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                buildRangeSpecification(criteria.getId(), CalendarViewSetting_.id),
                buildStringSpecification(criteria.getViewName(), CalendarViewSetting_.viewName),
                buildSpecification(criteria.getViewType(), CalendarViewSetting_.viewType),
                buildSpecification(criteria.getIsDefault(), CalendarViewSetting_.isDefault),
                buildSpecification(criteria.getShowProgramBookings(), CalendarViewSetting_.showProgramBookings),
                buildSpecification(criteria.getShowAnandKarajBookings(), CalendarViewSetting_.showAnandKarajBookings),
                buildSpecification(criteria.getShowRosterDuties(), CalendarViewSetting_.showRosterDuties),
                buildSpecification(criteria.getShowVolunteerDuties(), CalendarViewSetting_.showVolunteerDuties),
                buildSpecification(criteria.getShowPalkiDispatch(), CalendarViewSetting_.showPalkiDispatch),
                buildSpecification(criteria.getShowCancelledEvents(), CalendarViewSetting_.showCancelledEvents),
                buildRangeSpecification(criteria.getDefaultStartHour(), CalendarViewSetting_.defaultStartHour),
                buildRangeSpecification(criteria.getDefaultEndHour(), CalendarViewSetting_.defaultEndHour),
                buildRangeSpecification(criteria.getSlotDurationMinutes(), CalendarViewSetting_.slotDurationMinutes),
                buildStringSpecification(criteria.getColorProgramBooking(), CalendarViewSetting_.colorProgramBooking),
                buildStringSpecification(criteria.getColorAnandKaraj(), CalendarViewSetting_.colorAnandKaraj),
                buildStringSpecification(criteria.getColorRosterDuty(), CalendarViewSetting_.colorRosterDuty),
                buildStringSpecification(criteria.getColorVolunteerDuty(), CalendarViewSetting_.colorVolunteerDuty),
                buildStringSpecification(criteria.getColorPalkiDispatch(), CalendarViewSetting_.colorPalkiDispatch),
                buildStringSpecification(criteria.getCreatedBy(), CalendarViewSetting_.createdBy),
                buildRangeSpecification(criteria.getCreatedDate(), CalendarViewSetting_.createdDate)
            );
        }
        return specification;
    }
}
