package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.RosterDutyRepository;
import org.gnsg.v1.service.RosterDutyQueryService;
import org.gnsg.v1.service.RosterDutyService;
import org.gnsg.v1.service.criteria.RosterDutyCriteria;
import org.gnsg.v1.service.dto.RosterDutyDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.RosterDuty}.
 */
@RestController
@RequestMapping("/api/roster-duties")
public class RosterDutyResource {

    private static final Logger LOG = LoggerFactory.getLogger(RosterDutyResource.class);

    private static final String ENTITY_NAME = "rosterDuty";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final RosterDutyService rosterDutyService;

    private final RosterDutyRepository rosterDutyRepository;

    private final RosterDutyQueryService rosterDutyQueryService;

    public RosterDutyResource(
        RosterDutyService rosterDutyService,
        RosterDutyRepository rosterDutyRepository,
        RosterDutyQueryService rosterDutyQueryService
    ) {
        this.rosterDutyService = rosterDutyService;
        this.rosterDutyRepository = rosterDutyRepository;
        this.rosterDutyQueryService = rosterDutyQueryService;
    }

    /**
     * {@code POST  /roster-duties} : Create a new rosterDuty.
     *
     * @param rosterDutyDTO the rosterDutyDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new rosterDutyDTO, or with status {@code 400 (Bad Request)} if the rosterDuty has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<RosterDutyDTO> createRosterDuty(@Valid @RequestBody RosterDutyDTO rosterDutyDTO) throws URISyntaxException {
        LOG.debug("REST request to save RosterDuty : {}", rosterDutyDTO);
        if (rosterDutyDTO.getId() != null) {
            throw new BadRequestAlertException("A new rosterDuty cannot already have an ID", ENTITY_NAME, "idexists");
        }
        rosterDutyDTO = rosterDutyService.save(rosterDutyDTO);
        return ResponseEntity.created(new URI("/api/roster-duties/" + rosterDutyDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, rosterDutyDTO.getId().toString()))
            .body(rosterDutyDTO);
    }

    /**
     * {@code PUT  /roster-duties/:id} : Updates an existing rosterDuty.
     *
     * @param id the id of the rosterDutyDTO to save.
     * @param rosterDutyDTO the rosterDutyDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated rosterDutyDTO,
     * or with status {@code 400 (Bad Request)} if the rosterDutyDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the rosterDutyDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<RosterDutyDTO> updateRosterDuty(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody RosterDutyDTO rosterDutyDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update RosterDuty : {}, {}", id, rosterDutyDTO);
        if (rosterDutyDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, rosterDutyDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!rosterDutyRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        rosterDutyDTO = rosterDutyService.update(rosterDutyDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, rosterDutyDTO.getId().toString()))
            .body(rosterDutyDTO);
    }

    /**
     * {@code PATCH  /roster-duties/:id} : Partial updates given fields of an existing rosterDuty, field will ignore if it is null
     *
     * @param id the id of the rosterDutyDTO to save.
     * @param rosterDutyDTO the rosterDutyDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated rosterDutyDTO,
     * or with status {@code 400 (Bad Request)} if the rosterDutyDTO is not valid,
     * or with status {@code 404 (Not Found)} if the rosterDutyDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the rosterDutyDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<RosterDutyDTO> partialUpdateRosterDuty(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody RosterDutyDTO rosterDutyDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update RosterDuty partially : {}, {}", id, rosterDutyDTO);
        if (rosterDutyDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, rosterDutyDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!rosterDutyRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RosterDutyDTO> result = rosterDutyService.partialUpdate(rosterDutyDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, rosterDutyDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /roster-duties} : get all the Roster Duties.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Roster Duties in body.
     */
    @GetMapping("")
    public ResponseEntity<List<RosterDutyDTO>> getAllRosterDuties(
        RosterDutyCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get RosterDuties by criteria: {}", criteria);

        Page<RosterDutyDTO> page = rosterDutyQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /roster-duties/count} : count all the rosterDuties.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countRosterDuties(RosterDutyCriteria criteria) {
        LOG.debug("REST request to count RosterDuties by criteria: {}", criteria);
        return ResponseEntity.ok().body(rosterDutyQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /roster-duties/:id} : get the "id" rosterDuty.
     *
     * @param id the id of the rosterDutyDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the rosterDutyDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<RosterDutyDTO> getRosterDuty(@PathVariable("id") Long id) {
        LOG.debug("REST request to get RosterDuty : {}", id);
        Optional<RosterDutyDTO> rosterDutyDTO = rosterDutyService.findOne(id);
        return ResponseUtil.wrapOrNotFound(rosterDutyDTO);
    }

    /**
     * {@code DELETE  /roster-duties/:id} : delete the "id" rosterDuty.
     *
     * @param id the id of the rosterDutyDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRosterDuty(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete RosterDuty : {}", id);
        rosterDutyService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
