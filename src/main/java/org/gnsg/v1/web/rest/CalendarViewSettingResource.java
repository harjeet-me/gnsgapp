package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.CalendarViewSettingRepository;
import org.gnsg.v1.service.CalendarViewSettingQueryService;
import org.gnsg.v1.service.CalendarViewSettingService;
import org.gnsg.v1.service.criteria.CalendarViewSettingCriteria;
import org.gnsg.v1.service.dto.CalendarViewSettingDTO;
import org.gnsg.v1.web.rest.errors.BadRequestAlertException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link org.gnsg.v1.domain.CalendarViewSetting}.
 */
@RestController
@RequestMapping("/api/calendar-view-settings")
public class CalendarViewSettingResource {

    private static final Logger LOG = LoggerFactory.getLogger(CalendarViewSettingResource.class);

    private static final String ENTITY_NAME = "calendarViewSetting";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final CalendarViewSettingService calendarViewSettingService;

    private final CalendarViewSettingRepository calendarViewSettingRepository;

    private final CalendarViewSettingQueryService calendarViewSettingQueryService;

    public CalendarViewSettingResource(
        CalendarViewSettingService calendarViewSettingService,
        CalendarViewSettingRepository calendarViewSettingRepository,
        CalendarViewSettingQueryService calendarViewSettingQueryService
    ) {
        this.calendarViewSettingService = calendarViewSettingService;
        this.calendarViewSettingRepository = calendarViewSettingRepository;
        this.calendarViewSettingQueryService = calendarViewSettingQueryService;
    }

    /**
     * {@code POST  /calendar-view-settings} : Create a new calendarViewSetting.
     *
     * @param calendarViewSettingDTO the calendarViewSettingDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new calendarViewSettingDTO, or with status {@code 400 (Bad Request)} if the calendarViewSetting has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<CalendarViewSettingDTO> createCalendarViewSetting(
        @Valid @RequestBody CalendarViewSettingDTO calendarViewSettingDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save CalendarViewSetting : {}", calendarViewSettingDTO);
        if (calendarViewSettingDTO.getId() != null) {
            throw new BadRequestAlertException("A new calendarViewSetting cannot already have an ID", ENTITY_NAME, "idexists");
        }
        calendarViewSettingDTO = calendarViewSettingService.save(calendarViewSettingDTO);
        return ResponseEntity.created(new URI("/api/calendar-view-settings/" + calendarViewSettingDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, calendarViewSettingDTO.getId().toString()))
            .body(calendarViewSettingDTO);
    }

    /**
     * {@code PUT  /calendar-view-settings/:id} : Updates an existing calendarViewSetting.
     *
     * @param id the id of the calendarViewSettingDTO to save.
     * @param calendarViewSettingDTO the calendarViewSettingDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated calendarViewSettingDTO,
     * or with status {@code 400 (Bad Request)} if the calendarViewSettingDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the calendarViewSettingDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<CalendarViewSettingDTO> updateCalendarViewSetting(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody CalendarViewSettingDTO calendarViewSettingDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update CalendarViewSetting : {}, {}", id, calendarViewSettingDTO);
        if (calendarViewSettingDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, calendarViewSettingDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!calendarViewSettingRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        calendarViewSettingDTO = calendarViewSettingService.update(calendarViewSettingDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, calendarViewSettingDTO.getId().toString()))
            .body(calendarViewSettingDTO);
    }

    /**
     * {@code PATCH  /calendar-view-settings/:id} : Partial updates given fields of an existing calendarViewSetting, field will ignore if it is null
     *
     * @param id the id of the calendarViewSettingDTO to save.
     * @param calendarViewSettingDTO the calendarViewSettingDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated calendarViewSettingDTO,
     * or with status {@code 400 (Bad Request)} if the calendarViewSettingDTO is not valid,
     * or with status {@code 404 (Not Found)} if the calendarViewSettingDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the calendarViewSettingDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<CalendarViewSettingDTO> partialUpdateCalendarViewSetting(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody CalendarViewSettingDTO calendarViewSettingDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update CalendarViewSetting partially : {}, {}", id, calendarViewSettingDTO);
        if (calendarViewSettingDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, calendarViewSettingDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!calendarViewSettingRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<CalendarViewSettingDTO> result = calendarViewSettingService.partialUpdate(calendarViewSettingDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, calendarViewSettingDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /calendar-view-settings} : get all the Calendar View Settings.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Calendar View Settings in body.
     */
    @GetMapping("")
    public ResponseEntity<List<CalendarViewSettingDTO>> getAllCalendarViewSettings(CalendarViewSettingCriteria criteria) {
        LOG.debug("REST request to get CalendarViewSettings by criteria: {}", criteria);

        List<CalendarViewSettingDTO> entityList = calendarViewSettingQueryService.findByCriteria(criteria);
        return ResponseEntity.ok().body(entityList);
    }

    /**
     * {@code GET  /calendar-view-settings/count} : count all the calendarViewSettings.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countCalendarViewSettings(CalendarViewSettingCriteria criteria) {
        LOG.debug("REST request to count CalendarViewSettings by criteria: {}", criteria);
        return ResponseEntity.ok().body(calendarViewSettingQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /calendar-view-settings/:id} : get the "id" calendarViewSetting.
     *
     * @param id the id of the calendarViewSettingDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the calendarViewSettingDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<CalendarViewSettingDTO> getCalendarViewSetting(@PathVariable("id") Long id) {
        LOG.debug("REST request to get CalendarViewSetting : {}", id);
        Optional<CalendarViewSettingDTO> calendarViewSettingDTO = calendarViewSettingService.findOne(id);
        return ResponseUtil.wrapOrNotFound(calendarViewSettingDTO);
    }

    /**
     * {@code DELETE  /calendar-view-settings/:id} : delete the "id" calendarViewSetting.
     *
     * @param id the id of the calendarViewSettingDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCalendarViewSetting(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete CalendarViewSetting : {}", id);
        calendarViewSettingService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
