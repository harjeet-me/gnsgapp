package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.DutyAttendanceRepository;
import org.gnsg.v1.service.DutyAttendanceQueryService;
import org.gnsg.v1.service.DutyAttendanceService;
import org.gnsg.v1.service.criteria.DutyAttendanceCriteria;
import org.gnsg.v1.service.dto.DutyAttendanceDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.DutyAttendance}.
 */
@RestController
@RequestMapping("/api/duty-attendances")
public class DutyAttendanceResource {

    private static final Logger LOG = LoggerFactory.getLogger(DutyAttendanceResource.class);

    private static final String ENTITY_NAME = "dutyAttendance";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final DutyAttendanceService dutyAttendanceService;

    private final DutyAttendanceRepository dutyAttendanceRepository;

    private final DutyAttendanceQueryService dutyAttendanceQueryService;

    public DutyAttendanceResource(
        DutyAttendanceService dutyAttendanceService,
        DutyAttendanceRepository dutyAttendanceRepository,
        DutyAttendanceQueryService dutyAttendanceQueryService
    ) {
        this.dutyAttendanceService = dutyAttendanceService;
        this.dutyAttendanceRepository = dutyAttendanceRepository;
        this.dutyAttendanceQueryService = dutyAttendanceQueryService;
    }

    /**
     * {@code POST  /duty-attendances} : Create a new dutyAttendance.
     *
     * @param dutyAttendanceDTO the dutyAttendanceDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new dutyAttendanceDTO, or with status {@code 400 (Bad Request)} if the dutyAttendance has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DutyAttendanceDTO> createDutyAttendance(@Valid @RequestBody DutyAttendanceDTO dutyAttendanceDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save DutyAttendance : {}", dutyAttendanceDTO);
        if (dutyAttendanceDTO.getId() != null) {
            throw new BadRequestAlertException("A new dutyAttendance cannot already have an ID", ENTITY_NAME, "idexists");
        }
        dutyAttendanceDTO = dutyAttendanceService.save(dutyAttendanceDTO);
        return ResponseEntity.created(new URI("/api/duty-attendances/" + dutyAttendanceDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, dutyAttendanceDTO.getId().toString()))
            .body(dutyAttendanceDTO);
    }

    /**
     * {@code PUT  /duty-attendances/:id} : Updates an existing dutyAttendance.
     *
     * @param id the id of the dutyAttendanceDTO to save.
     * @param dutyAttendanceDTO the dutyAttendanceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dutyAttendanceDTO,
     * or with status {@code 400 (Bad Request)} if the dutyAttendanceDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the dutyAttendanceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DutyAttendanceDTO> updateDutyAttendance(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody DutyAttendanceDTO dutyAttendanceDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DutyAttendance : {}, {}", id, dutyAttendanceDTO);
        if (dutyAttendanceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dutyAttendanceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dutyAttendanceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        dutyAttendanceDTO = dutyAttendanceService.update(dutyAttendanceDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dutyAttendanceDTO.getId().toString()))
            .body(dutyAttendanceDTO);
    }

    /**
     * {@code PATCH  /duty-attendances/:id} : Partial updates given fields of an existing dutyAttendance, field will ignore if it is null
     *
     * @param id the id of the dutyAttendanceDTO to save.
     * @param dutyAttendanceDTO the dutyAttendanceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dutyAttendanceDTO,
     * or with status {@code 400 (Bad Request)} if the dutyAttendanceDTO is not valid,
     * or with status {@code 404 (Not Found)} if the dutyAttendanceDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the dutyAttendanceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DutyAttendanceDTO> partialUpdateDutyAttendance(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody DutyAttendanceDTO dutyAttendanceDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update DutyAttendance partially : {}, {}", id, dutyAttendanceDTO);
        if (dutyAttendanceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dutyAttendanceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dutyAttendanceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DutyAttendanceDTO> result = dutyAttendanceService.partialUpdate(dutyAttendanceDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dutyAttendanceDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /duty-attendances} : get all the Duty Attendances.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Duty Attendances in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DutyAttendanceDTO>> getAllDutyAttendances(
        DutyAttendanceCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get DutyAttendances by criteria: {}", criteria);

        Page<DutyAttendanceDTO> page = dutyAttendanceQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /duty-attendances/count} : count all the dutyAttendances.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countDutyAttendances(DutyAttendanceCriteria criteria) {
        LOG.debug("REST request to count DutyAttendances by criteria: {}", criteria);
        return ResponseEntity.ok().body(dutyAttendanceQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /duty-attendances/:id} : get the "id" dutyAttendance.
     *
     * @param id the id of the dutyAttendanceDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the dutyAttendanceDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DutyAttendanceDTO> getDutyAttendance(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DutyAttendance : {}", id);
        Optional<DutyAttendanceDTO> dutyAttendanceDTO = dutyAttendanceService.findOne(id);
        return ResponseUtil.wrapOrNotFound(dutyAttendanceDTO);
    }

    /**
     * {@code DELETE  /duty-attendances/:id} : delete the "id" dutyAttendance.
     *
     * @param id the id of the dutyAttendanceDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDutyAttendance(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DutyAttendance : {}", id);
        dutyAttendanceService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
