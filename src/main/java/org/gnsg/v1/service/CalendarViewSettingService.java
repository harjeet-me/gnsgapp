package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.CalendarViewSetting;
import org.gnsg.v1.repository.CalendarViewSettingRepository;
import org.gnsg.v1.service.dto.CalendarViewSettingDTO;
import org.gnsg.v1.service.mapper.CalendarViewSettingMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.CalendarViewSetting}.
 */
@Service
@Transactional
public class CalendarViewSettingService {

    private static final Logger LOG = LoggerFactory.getLogger(CalendarViewSettingService.class);

    private final CalendarViewSettingRepository calendarViewSettingRepository;

    private final CalendarViewSettingMapper calendarViewSettingMapper;

    public CalendarViewSettingService(
        CalendarViewSettingRepository calendarViewSettingRepository,
        CalendarViewSettingMapper calendarViewSettingMapper
    ) {
        this.calendarViewSettingRepository = calendarViewSettingRepository;
        this.calendarViewSettingMapper = calendarViewSettingMapper;
    }

    /**
     * Save a calendarViewSetting.
     *
     * @param calendarViewSettingDTO the entity to save.
     * @return the persisted entity.
     */
    public CalendarViewSettingDTO save(CalendarViewSettingDTO calendarViewSettingDTO) {
        LOG.debug("Request to save CalendarViewSetting : {}", calendarViewSettingDTO);
        CalendarViewSetting calendarViewSetting = calendarViewSettingMapper.toEntity(calendarViewSettingDTO);
        calendarViewSetting = calendarViewSettingRepository.save(calendarViewSetting);
        return calendarViewSettingMapper.toDto(calendarViewSetting);
    }

    /**
     * Update a calendarViewSetting.
     *
     * @param calendarViewSettingDTO the entity to save.
     * @return the persisted entity.
     */
    public CalendarViewSettingDTO update(CalendarViewSettingDTO calendarViewSettingDTO) {
        LOG.debug("Request to update CalendarViewSetting : {}", calendarViewSettingDTO);
        CalendarViewSetting calendarViewSetting = calendarViewSettingMapper.toEntity(calendarViewSettingDTO);
        calendarViewSetting = calendarViewSettingRepository.save(calendarViewSetting);
        return calendarViewSettingMapper.toDto(calendarViewSetting);
    }

    /**
     * Partially update a calendarViewSetting.
     *
     * @param calendarViewSettingDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<CalendarViewSettingDTO> partialUpdate(CalendarViewSettingDTO calendarViewSettingDTO) {
        LOG.debug("Request to partially update CalendarViewSetting : {}", calendarViewSettingDTO);

        return calendarViewSettingRepository
            .findById(calendarViewSettingDTO.getId())
            .map(existingCalendarViewSetting -> {
                calendarViewSettingMapper.partialUpdate(existingCalendarViewSetting, calendarViewSettingDTO);

                return existingCalendarViewSetting;
            })
            .map(calendarViewSettingRepository::save)
            .map(calendarViewSettingMapper::toDto);
    }

    /**
     * Get one calendarViewSetting by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<CalendarViewSettingDTO> findOne(Long id) {
        LOG.debug("Request to get CalendarViewSetting : {}", id);
        return calendarViewSettingRepository.findById(id).map(calendarViewSettingMapper::toDto);
    }

    /**
     * Delete the calendarViewSetting by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete CalendarViewSetting : {}", id);
        calendarViewSettingRepository.deleteById(id);
    }
}
