package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.ProgramListReportRepository;
import org.gnsg.v1.service.ProgramListReportQueryService;
import org.gnsg.v1.service.ProgramListReportService;
import org.gnsg.v1.service.criteria.ProgramListReportCriteria;
import org.gnsg.v1.service.dto.ProgramListReportDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.ProgramListReport}.
 */
@RestController
@RequestMapping("/api/program-list-reports")
public class ProgramListReportResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProgramListReportResource.class);

    private static final String ENTITY_NAME = "programListReport";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final ProgramListReportService programListReportService;

    private final ProgramListReportRepository programListReportRepository;

    private final ProgramListReportQueryService programListReportQueryService;

    public ProgramListReportResource(
        ProgramListReportService programListReportService,
        ProgramListReportRepository programListReportRepository,
        ProgramListReportQueryService programListReportQueryService
    ) {
        this.programListReportService = programListReportService;
        this.programListReportRepository = programListReportRepository;
        this.programListReportQueryService = programListReportQueryService;
    }

    /**
     * {@code POST  /program-list-reports} : Create a new programListReport.
     *
     * @param programListReportDTO the programListReportDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new programListReportDTO, or with status {@code 400 (Bad Request)} if the programListReport has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ProgramListReportDTO> createProgramListReport(@Valid @RequestBody ProgramListReportDTO programListReportDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save ProgramListReport : {}", programListReportDTO);
        if (programListReportDTO.getId() != null) {
            throw new BadRequestAlertException("A new programListReport cannot already have an ID", ENTITY_NAME, "idexists");
        }
        programListReportDTO = programListReportService.save(programListReportDTO);
        return ResponseEntity.created(new URI("/api/program-list-reports/" + programListReportDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, programListReportDTO.getId().toString()))
            .body(programListReportDTO);
    }

    /**
     * {@code PUT  /program-list-reports/:id} : Updates an existing programListReport.
     *
     * @param id the id of the programListReportDTO to save.
     * @param programListReportDTO the programListReportDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated programListReportDTO,
     * or with status {@code 400 (Bad Request)} if the programListReportDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the programListReportDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProgramListReportDTO> updateProgramListReport(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ProgramListReportDTO programListReportDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProgramListReport : {}, {}", id, programListReportDTO);
        if (programListReportDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, programListReportDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!programListReportRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        programListReportDTO = programListReportService.update(programListReportDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, programListReportDTO.getId().toString()))
            .body(programListReportDTO);
    }

    /**
     * {@code PATCH  /program-list-reports/:id} : Partial updates given fields of an existing programListReport, field will ignore if it is null
     *
     * @param id the id of the programListReportDTO to save.
     * @param programListReportDTO the programListReportDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated programListReportDTO,
     * or with status {@code 400 (Bad Request)} if the programListReportDTO is not valid,
     * or with status {@code 404 (Not Found)} if the programListReportDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the programListReportDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ProgramListReportDTO> partialUpdateProgramListReport(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ProgramListReportDTO programListReportDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update ProgramListReport partially : {}, {}", id, programListReportDTO);
        if (programListReportDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, programListReportDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!programListReportRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProgramListReportDTO> result = programListReportService.partialUpdate(programListReportDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, programListReportDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /program-list-reports} : get all the Program List Reports.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Program List Reports in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ProgramListReportDTO>> getAllProgramListReports(
        ProgramListReportCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ProgramListReports by criteria: {}", criteria);

        Page<ProgramListReportDTO> page = programListReportQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /program-list-reports/count} : count all the programListReports.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countProgramListReports(ProgramListReportCriteria criteria) {
        LOG.debug("REST request to count ProgramListReports by criteria: {}", criteria);
        return ResponseEntity.ok().body(programListReportQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /program-list-reports/:id} : get the "id" programListReport.
     *
     * @param id the id of the programListReportDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the programListReportDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProgramListReportDTO> getProgramListReport(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProgramListReport : {}", id);
        Optional<ProgramListReportDTO> programListReportDTO = programListReportService.findOne(id);
        return ResponseUtil.wrapOrNotFound(programListReportDTO);
    }

    /**
     * {@code DELETE  /program-list-reports/:id} : delete the "id" programListReport.
     *
     * @param id the id of the programListReportDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProgramListReport(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProgramListReport : {}", id);
        programListReportService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
