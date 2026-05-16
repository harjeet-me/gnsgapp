package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.AuditEventRepository;
import org.gnsg.v1.service.AuditEventQueryService;
import org.gnsg.v1.service.AuditEventService;
import org.gnsg.v1.service.criteria.AuditEventCriteria;
import org.gnsg.v1.service.dto.AuditEventDTO;
import org.gnsg.v1.web.rest.errors.BadRequestAlertException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link org.gnsg.v1.domain.AuditEvent}.
 */
@RestController
@RequestMapping("/api/audit-events")
public class AuditEventResource {

    private static final Logger LOG = LoggerFactory.getLogger(AuditEventResource.class);

    private static final String ENTITY_NAME = "auditEvent";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final AuditEventService auditEventService;

    private final AuditEventRepository auditEventRepository;

    private final AuditEventQueryService auditEventQueryService;

    public AuditEventResource(
        AuditEventService auditEventService,
        AuditEventRepository auditEventRepository,
        AuditEventQueryService auditEventQueryService
    ) {
        this.auditEventService = auditEventService;
        this.auditEventRepository = auditEventRepository;
        this.auditEventQueryService = auditEventQueryService;
    }

    /**
     * {@code POST  /audit-events} : Create a new auditEvent.
     *
     * @param auditEventDTO the auditEventDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new auditEventDTO, or with status {@code 400 (Bad Request)} if the auditEvent has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AuditEventDTO> createAuditEvent(@Valid @RequestBody AuditEventDTO auditEventDTO) throws URISyntaxException {
        LOG.debug("REST request to save AuditEvent : {}", auditEventDTO);
        if (auditEventDTO.getId() != null) {
            throw new BadRequestAlertException("A new auditEvent cannot already have an ID", ENTITY_NAME, "idexists");
        }
        auditEventDTO = auditEventService.save(auditEventDTO);
        return ResponseEntity.created(new URI("/api/audit-events/" + auditEventDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, auditEventDTO.getId().toString()))
            .body(auditEventDTO);
    }

    /**
     * {@code PUT  /audit-events/:id} : Updates an existing auditEvent.
     *
     * @param id the id of the auditEventDTO to save.
     * @param auditEventDTO the auditEventDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated auditEventDTO,
     * or with status {@code 400 (Bad Request)} if the auditEventDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the auditEventDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AuditEventDTO> updateAuditEvent(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody AuditEventDTO auditEventDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update AuditEvent : {}, {}", id, auditEventDTO);
        if (auditEventDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, auditEventDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!auditEventRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        auditEventDTO = auditEventService.update(auditEventDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, auditEventDTO.getId().toString()))
            .body(auditEventDTO);
    }

    /**
     * {@code PATCH  /audit-events/:id} : Partial updates given fields of an existing auditEvent, field will ignore if it is null
     *
     * @param id the id of the auditEventDTO to save.
     * @param auditEventDTO the auditEventDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated auditEventDTO,
     * or with status {@code 400 (Bad Request)} if the auditEventDTO is not valid,
     * or with status {@code 404 (Not Found)} if the auditEventDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the auditEventDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AuditEventDTO> partialUpdateAuditEvent(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody AuditEventDTO auditEventDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update AuditEvent partially : {}, {}", id, auditEventDTO);
        if (auditEventDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, auditEventDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!auditEventRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AuditEventDTO> result = auditEventService.partialUpdate(auditEventDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, auditEventDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /audit-events} : get all the Audit Events.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Audit Events in body.
     */
    @GetMapping("")
    public ResponseEntity<List<AuditEventDTO>> getAllAuditEvents(
        AuditEventCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get AuditEvents by criteria: {}", criteria);

        Page<AuditEventDTO> page = auditEventQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /audit-events/count} : count all the auditEvents.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countAuditEvents(AuditEventCriteria criteria) {
        LOG.debug("REST request to count AuditEvents by criteria: {}", criteria);
        return ResponseEntity.ok().body(auditEventQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /audit-events/:id} : get the "id" auditEvent.
     *
     * @param id the id of the auditEventDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the auditEventDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AuditEventDTO> getAuditEvent(@PathVariable("id") Long id) {
        LOG.debug("REST request to get AuditEvent : {}", id);
        Optional<AuditEventDTO> auditEventDTO = auditEventService.findOne(id);
        return ResponseUtil.wrapOrNotFound(auditEventDTO);
    }

    /**
     * {@code DELETE  /audit-events/:id} : delete the "id" auditEvent.
     *
     * @param id the id of the auditEventDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuditEvent(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete AuditEvent : {}", id);
        auditEventService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
