package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.AutomationJobLogRepository;
import org.gnsg.v1.service.AutomationJobLogQueryService;
import org.gnsg.v1.service.AutomationJobLogService;
import org.gnsg.v1.service.criteria.AutomationJobLogCriteria;
import org.gnsg.v1.service.dto.AutomationJobLogDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.AutomationJobLog}.
 */
@RestController
@RequestMapping("/api/automation-job-logs")
public class AutomationJobLogResource {

    private static final Logger LOG = LoggerFactory.getLogger(AutomationJobLogResource.class);

    private static final String ENTITY_NAME = "automationJobLog";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final AutomationJobLogService automationJobLogService;

    private final AutomationJobLogRepository automationJobLogRepository;

    private final AutomationJobLogQueryService automationJobLogQueryService;

    public AutomationJobLogResource(
        AutomationJobLogService automationJobLogService,
        AutomationJobLogRepository automationJobLogRepository,
        AutomationJobLogQueryService automationJobLogQueryService
    ) {
        this.automationJobLogService = automationJobLogService;
        this.automationJobLogRepository = automationJobLogRepository;
        this.automationJobLogQueryService = automationJobLogQueryService;
    }

    /**
     * {@code POST  /automation-job-logs} : Create a new automationJobLog.
     *
     * @param automationJobLogDTO the automationJobLogDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new automationJobLogDTO, or with status {@code 400 (Bad Request)} if the automationJobLog has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AutomationJobLogDTO> createAutomationJobLog(@Valid @RequestBody AutomationJobLogDTO automationJobLogDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save AutomationJobLog : {}", automationJobLogDTO);
        if (automationJobLogDTO.getId() != null) {
            throw new BadRequestAlertException("A new automationJobLog cannot already have an ID", ENTITY_NAME, "idexists");
        }
        automationJobLogDTO = automationJobLogService.save(automationJobLogDTO);
        return ResponseEntity.created(new URI("/api/automation-job-logs/" + automationJobLogDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, automationJobLogDTO.getId().toString()))
            .body(automationJobLogDTO);
    }

    /**
     * {@code PUT  /automation-job-logs/:id} : Updates an existing automationJobLog.
     *
     * @param id the id of the automationJobLogDTO to save.
     * @param automationJobLogDTO the automationJobLogDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated automationJobLogDTO,
     * or with status {@code 400 (Bad Request)} if the automationJobLogDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the automationJobLogDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AutomationJobLogDTO> updateAutomationJobLog(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody AutomationJobLogDTO automationJobLogDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update AutomationJobLog : {}, {}", id, automationJobLogDTO);
        if (automationJobLogDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, automationJobLogDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!automationJobLogRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        automationJobLogDTO = automationJobLogService.update(automationJobLogDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, automationJobLogDTO.getId().toString()))
            .body(automationJobLogDTO);
    }

    /**
     * {@code PATCH  /automation-job-logs/:id} : Partial updates given fields of an existing automationJobLog, field will ignore if it is null
     *
     * @param id the id of the automationJobLogDTO to save.
     * @param automationJobLogDTO the automationJobLogDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated automationJobLogDTO,
     * or with status {@code 400 (Bad Request)} if the automationJobLogDTO is not valid,
     * or with status {@code 404 (Not Found)} if the automationJobLogDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the automationJobLogDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AutomationJobLogDTO> partialUpdateAutomationJobLog(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody AutomationJobLogDTO automationJobLogDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update AutomationJobLog partially : {}, {}", id, automationJobLogDTO);
        if (automationJobLogDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, automationJobLogDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!automationJobLogRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AutomationJobLogDTO> result = automationJobLogService.partialUpdate(automationJobLogDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, automationJobLogDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /automation-job-logs} : get all the Automation Job Logs.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Automation Job Logs in body.
     */
    @GetMapping("")
    public ResponseEntity<List<AutomationJobLogDTO>> getAllAutomationJobLogs(
        AutomationJobLogCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get AutomationJobLogs by criteria: {}", criteria);

        Page<AutomationJobLogDTO> page = automationJobLogQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /automation-job-logs/count} : count all the automationJobLogs.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countAutomationJobLogs(AutomationJobLogCriteria criteria) {
        LOG.debug("REST request to count AutomationJobLogs by criteria: {}", criteria);
        return ResponseEntity.ok().body(automationJobLogQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /automation-job-logs/:id} : get the "id" automationJobLog.
     *
     * @param id the id of the automationJobLogDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the automationJobLogDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AutomationJobLogDTO> getAutomationJobLog(@PathVariable("id") Long id) {
        LOG.debug("REST request to get AutomationJobLog : {}", id);
        Optional<AutomationJobLogDTO> automationJobLogDTO = automationJobLogService.findOne(id);
        return ResponseUtil.wrapOrNotFound(automationJobLogDTO);
    }

    /**
     * {@code DELETE  /automation-job-logs/:id} : delete the "id" automationJobLog.
     *
     * @param id the id of the automationJobLogDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAutomationJobLog(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete AutomationJobLog : {}", id);
        automationJobLogService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
