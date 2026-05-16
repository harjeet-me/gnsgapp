package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.CalendarEvent;
import org.gnsg.v1.repository.CalendarEventRepository;
import org.gnsg.v1.service.dto.CalendarEventDTO;
import org.gnsg.v1.service.mapper.CalendarEventMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.CalendarEvent}.
 */
@Service
@Transactional
public class CalendarEventService {

    private static final Logger LOG = LoggerFactory.getLogger(CalendarEventService.class);

    private final CalendarEventRepository calendarEventRepository;

    private final CalendarEventMapper calendarEventMapper;

    public CalendarEventService(CalendarEventRepository calendarEventRepository, CalendarEventMapper calendarEventMapper) {
        this.calendarEventRepository = calendarEventRepository;
        this.calendarEventMapper = calendarEventMapper;
    }

    /**
     * Save a calendarEvent.
     *
     * @param calendarEventDTO the entity to save.
     * @return the persisted entity.
     */
    public CalendarEventDTO save(CalendarEventDTO calendarEventDTO) {
        LOG.debug("Request to save CalendarEvent : {}", calendarEventDTO);
        CalendarEvent calendarEvent = calendarEventMapper.toEntity(calendarEventDTO);
        calendarEvent = calendarEventRepository.save(calendarEvent);
        return calendarEventMapper.toDto(calendarEvent);
    }

    /**
     * Update a calendarEvent.
     *
     * @param calendarEventDTO the entity to save.
     * @return the persisted entity.
     */
    public CalendarEventDTO update(CalendarEventDTO calendarEventDTO) {
        LOG.debug("Request to update CalendarEvent : {}", calendarEventDTO);
        CalendarEvent calendarEvent = calendarEventMapper.toEntity(calendarEventDTO);
        calendarEvent = calendarEventRepository.save(calendarEvent);
        return calendarEventMapper.toDto(calendarEvent);
    }

    /**
     * Partially update a calendarEvent.
     *
     * @param calendarEventDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<CalendarEventDTO> partialUpdate(CalendarEventDTO calendarEventDTO) {
        LOG.debug("Request to partially update CalendarEvent : {}", calendarEventDTO);

        return calendarEventRepository
            .findById(calendarEventDTO.getId())
            .map(existingCalendarEvent -> {
                calendarEventMapper.partialUpdate(existingCalendarEvent, calendarEventDTO);

                return existingCalendarEvent;
            })
            .map(calendarEventRepository::save)
            .map(calendarEventMapper::toDto);
    }

    /**
     * Get all the calendarEvents with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<CalendarEventDTO> findAllWithEagerRelationships(Pageable pageable) {
        return calendarEventRepository.findAllWithEagerRelationships(pageable).map(calendarEventMapper::toDto);
    }

    /**
     * Get one calendarEvent by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<CalendarEventDTO> findOne(Long id) {
        LOG.debug("Request to get CalendarEvent : {}", id);
        return calendarEventRepository.findOneWithEagerRelationships(id).map(calendarEventMapper::toDto);
    }

    /**
     * Delete the calendarEvent by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete CalendarEvent : {}", id);
        calendarEventRepository.deleteById(id);
    }
}
