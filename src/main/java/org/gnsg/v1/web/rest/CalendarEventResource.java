package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.CalendarEventRepository;
import org.gnsg.v1.service.CalendarEventQueryService;
import org.gnsg.v1.service.CalendarEventService;
import org.gnsg.v1.service.criteria.CalendarEventCriteria;
import org.gnsg.v1.service.dto.CalendarEventDTO;
import org.gnsg.v1.web.rest.errors.BadRequestAlertException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link org.gnsg.v1.domain.CalendarEvent}.
 */
@RestController
@RequestMapping("/api/calendar-events")
public class CalendarEventResource {

    private static final Logger LOG = LoggerFactory.getLogger(CalendarEventResource.class);

    private static final String ENTITY_NAME = "calendarEvent";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final CalendarEventService calendarEventService;

    private final CalendarEventRepository calendarEventRepository;

    private final CalendarEventQueryService calendarEventQueryService;

    public CalendarEventResource(
        CalendarEventService calendarEventService,
        CalendarEventRepository calendarEventRepository,
        CalendarEventQueryService calendarEventQueryService
    ) {
        this.calendarEventService = calendarEventService;
        this.calendarEventRepository = calendarEventRepository;
        this.calendarEventQueryService = calendarEventQueryService;
    }

    /**
     * {@code POST  /calendar-events} : Create a new calendarEvent.
     *
     * @param calendarEventDTO the calendarEventDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new calendarEventDTO, or with status {@code 400 (Bad Request)} if the calendarEvent has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<CalendarEventDTO> createCalendarEvent(@Valid @RequestBody CalendarEventDTO calendarEventDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save CalendarEvent : {}", calendarEventDTO);
        if (calendarEventDTO.getId() != null) {
            throw new BadRequestAlertException("A new calendarEvent cannot already have an ID", ENTITY_NAME, "idexists");
        }
        calendarEventDTO = calendarEventService.save(calendarEventDTO);
        return ResponseEntity.created(new URI("/api/calendar-events/" + calendarEventDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, calendarEventDTO.getId().toString()))
            .body(calendarEventDTO);
    }

    /**
     * {@code PUT  /calendar-events/:id} : Updates an existing calendarEvent.
     *
     * @param id the id of the calendarEventDTO to save.
     * @param calendarEventDTO the calendarEventDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated calendarEventDTO,
     * or with status {@code 400 (Bad Request)} if the calendarEventDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the calendarEventDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<CalendarEventDTO> updateCalendarEvent(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody CalendarEventDTO calendarEventDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update CalendarEvent : {}, {}", id, calendarEventDTO);
        if (calendarEventDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, calendarEventDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!calendarEventRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        calendarEventDTO = calendarEventService.update(calendarEventDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, calendarEventDTO.getId().toString()))
            .body(calendarEventDTO);
    }

    /**
     * {@code PATCH  /calendar-events/:id} : Partial updates given fields of an existing calendarEvent, field will ignore if it is null
     *
     * @param id the id of the calendarEventDTO to save.
     * @param calendarEventDTO the calendarEventDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated calendarEventDTO,
     * or with status {@code 400 (Bad Request)} if the calendarEventDTO is not valid,
     * or with status {@code 404 (Not Found)} if the calendarEventDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the calendarEventDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<CalendarEventDTO> partialUpdateCalendarEvent(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody CalendarEventDTO calendarEventDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update CalendarEvent partially : {}, {}", id, calendarEventDTO);
        if (calendarEventDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, calendarEventDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!calendarEventRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<CalendarEventDTO> result = calendarEventService.partialUpdate(calendarEventDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, calendarEventDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /calendar-events} : get all the Calendar Events.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Calendar Events in body.
     */
    @GetMapping("")
    public ResponseEntity<List<CalendarEventDTO>> getAllCalendarEvents(CalendarEventCriteria criteria) {
        LOG.debug("REST request to get CalendarEvents by criteria: {}", criteria);

        List<CalendarEventDTO> entityList = calendarEventQueryService.findByCriteria(criteria);
        return ResponseEntity.ok().body(entityList);
    }

    /**
     * {@code GET  /calendar-events/count} : count all the calendarEvents.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countCalendarEvents(CalendarEventCriteria criteria) {
        LOG.debug("REST request to count CalendarEvents by criteria: {}", criteria);
        return ResponseEntity.ok().body(calendarEventQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /calendar-events/:id} : get the "id" calendarEvent.
     *
     * @param id the id of the calendarEventDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the calendarEventDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<CalendarEventDTO> getCalendarEvent(@PathVariable("id") Long id) {
        LOG.debug("REST request to get CalendarEvent : {}", id);
        Optional<CalendarEventDTO> calendarEventDTO = calendarEventService.findOne(id);
        return ResponseUtil.wrapOrNotFound(calendarEventDTO);
    }

    /**
     * {@code DELETE  /calendar-events/:id} : delete the "id" calendarEvent.
     *
     * @param id the id of the calendarEventDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCalendarEvent(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete CalendarEvent : {}", id);
        calendarEventService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
