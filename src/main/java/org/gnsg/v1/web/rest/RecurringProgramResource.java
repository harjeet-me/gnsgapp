package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.RecurringProgramRepository;
import org.gnsg.v1.service.RecurringProgramQueryService;
import org.gnsg.v1.service.RecurringProgramService;
import org.gnsg.v1.service.criteria.RecurringProgramCriteria;
import org.gnsg.v1.service.dto.RecurringProgramDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.RecurringProgram}.
 */
@RestController
@RequestMapping("/api/recurring-programs")
public class RecurringProgramResource {

    private static final Logger LOG = LoggerFactory.getLogger(RecurringProgramResource.class);

    private static final String ENTITY_NAME = "recurringProgram";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final RecurringProgramService recurringProgramService;

    private final RecurringProgramRepository recurringProgramRepository;

    private final RecurringProgramQueryService recurringProgramQueryService;

    public RecurringProgramResource(
        RecurringProgramService recurringProgramService,
        RecurringProgramRepository recurringProgramRepository,
        RecurringProgramQueryService recurringProgramQueryService
    ) {
        this.recurringProgramService = recurringProgramService;
        this.recurringProgramRepository = recurringProgramRepository;
        this.recurringProgramQueryService = recurringProgramQueryService;
    }

    /**
     * {@code POST  /recurring-programs} : Create a new recurringProgram.
     *
     * @param recurringProgramDTO the recurringProgramDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new recurringProgramDTO, or with status {@code 400 (Bad Request)} if the recurringProgram has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<RecurringProgramDTO> createRecurringProgram(@Valid @RequestBody RecurringProgramDTO recurringProgramDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save RecurringProgram : {}", recurringProgramDTO);
        if (recurringProgramDTO.getId() != null) {
            throw new BadRequestAlertException("A new recurringProgram cannot already have an ID", ENTITY_NAME, "idexists");
        }
        recurringProgramDTO = recurringProgramService.save(recurringProgramDTO);
        return ResponseEntity.created(new URI("/api/recurring-programs/" + recurringProgramDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, recurringProgramDTO.getId().toString()))
            .body(recurringProgramDTO);
    }

    /**
     * {@code PUT  /recurring-programs/:id} : Updates an existing recurringProgram.
     *
     * @param id the id of the recurringProgramDTO to save.
     * @param recurringProgramDTO the recurringProgramDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated recurringProgramDTO,
     * or with status {@code 400 (Bad Request)} if the recurringProgramDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the recurringProgramDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<RecurringProgramDTO> updateRecurringProgram(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody RecurringProgramDTO recurringProgramDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update RecurringProgram : {}, {}", id, recurringProgramDTO);
        if (recurringProgramDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, recurringProgramDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!recurringProgramRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        recurringProgramDTO = recurringProgramService.update(recurringProgramDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, recurringProgramDTO.getId().toString()))
            .body(recurringProgramDTO);
    }

    /**
     * {@code PATCH  /recurring-programs/:id} : Partial updates given fields of an existing recurringProgram, field will ignore if it is null
     *
     * @param id the id of the recurringProgramDTO to save.
     * @param recurringProgramDTO the recurringProgramDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated recurringProgramDTO,
     * or with status {@code 400 (Bad Request)} if the recurringProgramDTO is not valid,
     * or with status {@code 404 (Not Found)} if the recurringProgramDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the recurringProgramDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<RecurringProgramDTO> partialUpdateRecurringProgram(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody RecurringProgramDTO recurringProgramDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update RecurringProgram partially : {}, {}", id, recurringProgramDTO);
        if (recurringProgramDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, recurringProgramDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!recurringProgramRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RecurringProgramDTO> result = recurringProgramService.partialUpdate(recurringProgramDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, recurringProgramDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /recurring-programs} : get all the Recurring Programs.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Recurring Programs in body.
     */
    @GetMapping("")
    public ResponseEntity<List<RecurringProgramDTO>> getAllRecurringPrograms(
        RecurringProgramCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get RecurringPrograms by criteria: {}", criteria);

        Page<RecurringProgramDTO> page = recurringProgramQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /recurring-programs/count} : count all the recurringPrograms.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countRecurringPrograms(RecurringProgramCriteria criteria) {
        LOG.debug("REST request to count RecurringPrograms by criteria: {}", criteria);
        return ResponseEntity.ok().body(recurringProgramQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /recurring-programs/:id} : get the "id" recurringProgram.
     *
     * @param id the id of the recurringProgramDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the recurringProgramDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<RecurringProgramDTO> getRecurringProgram(@PathVariable("id") Long id) {
        LOG.debug("REST request to get RecurringProgram : {}", id);
        Optional<RecurringProgramDTO> recurringProgramDTO = recurringProgramService.findOne(id);
        return ResponseUtil.wrapOrNotFound(recurringProgramDTO);
    }

    /**
     * {@code DELETE  /recurring-programs/:id} : delete the "id" recurringProgram.
     *
     * @param id the id of the recurringProgramDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecurringProgram(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete RecurringProgram : {}", id);
        recurringProgramService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
