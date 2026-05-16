package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.ProgramDefinitionRepository;
import org.gnsg.v1.service.ProgramDefinitionQueryService;
import org.gnsg.v1.service.ProgramDefinitionService;
import org.gnsg.v1.service.criteria.ProgramDefinitionCriteria;
import org.gnsg.v1.service.dto.ProgramDefinitionDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.ProgramDefinition}.
 */
@RestController
@RequestMapping("/api/program-definitions")
public class ProgramDefinitionResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProgramDefinitionResource.class);

    private static final String ENTITY_NAME = "programDefinition";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final ProgramDefinitionService programDefinitionService;

    private final ProgramDefinitionRepository programDefinitionRepository;

    private final ProgramDefinitionQueryService programDefinitionQueryService;

    public ProgramDefinitionResource(
        ProgramDefinitionService programDefinitionService,
        ProgramDefinitionRepository programDefinitionRepository,
        ProgramDefinitionQueryService programDefinitionQueryService
    ) {
        this.programDefinitionService = programDefinitionService;
        this.programDefinitionRepository = programDefinitionRepository;
        this.programDefinitionQueryService = programDefinitionQueryService;
    }

    /**
     * {@code POST  /program-definitions} : Create a new programDefinition.
     *
     * @param programDefinitionDTO the programDefinitionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new programDefinitionDTO, or with status {@code 400 (Bad Request)} if the programDefinition has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ProgramDefinitionDTO> createProgramDefinition(@Valid @RequestBody ProgramDefinitionDTO programDefinitionDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save ProgramDefinition : {}", programDefinitionDTO);
        if (programDefinitionDTO.getId() != null) {
            throw new BadRequestAlertException("A new programDefinition cannot already have an ID", ENTITY_NAME, "idexists");
        }
        programDefinitionDTO = programDefinitionService.save(programDefinitionDTO);
        return ResponseEntity.created(new URI("/api/program-definitions/" + programDefinitionDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, programDefinitionDTO.getId().toString()))
            .body(programDefinitionDTO);
    }

    /**
     * {@code PUT  /program-definitions/:id} : Updates an existing programDefinition.
     *
     * @param id the id of the programDefinitionDTO to save.
     * @param programDefinitionDTO the programDefinitionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated programDefinitionDTO,
     * or with status {@code 400 (Bad Request)} if the programDefinitionDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the programDefinitionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProgramDefinitionDTO> updateProgramDefinition(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ProgramDefinitionDTO programDefinitionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProgramDefinition : {}, {}", id, programDefinitionDTO);
        if (programDefinitionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, programDefinitionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!programDefinitionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        programDefinitionDTO = programDefinitionService.update(programDefinitionDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, programDefinitionDTO.getId().toString()))
            .body(programDefinitionDTO);
    }

    /**
     * {@code PATCH  /program-definitions/:id} : Partial updates given fields of an existing programDefinition, field will ignore if it is null
     *
     * @param id the id of the programDefinitionDTO to save.
     * @param programDefinitionDTO the programDefinitionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated programDefinitionDTO,
     * or with status {@code 400 (Bad Request)} if the programDefinitionDTO is not valid,
     * or with status {@code 404 (Not Found)} if the programDefinitionDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the programDefinitionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ProgramDefinitionDTO> partialUpdateProgramDefinition(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ProgramDefinitionDTO programDefinitionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update ProgramDefinition partially : {}, {}", id, programDefinitionDTO);
        if (programDefinitionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, programDefinitionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!programDefinitionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProgramDefinitionDTO> result = programDefinitionService.partialUpdate(programDefinitionDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, programDefinitionDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /program-definitions} : get all the Program Definitions.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Program Definitions in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ProgramDefinitionDTO>> getAllProgramDefinitions(
        ProgramDefinitionCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ProgramDefinitions by criteria: {}", criteria);

        Page<ProgramDefinitionDTO> page = programDefinitionQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /program-definitions/count} : count all the programDefinitions.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countProgramDefinitions(ProgramDefinitionCriteria criteria) {
        LOG.debug("REST request to count ProgramDefinitions by criteria: {}", criteria);
        return ResponseEntity.ok().body(programDefinitionQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /program-definitions/:id} : get the "id" programDefinition.
     *
     * @param id the id of the programDefinitionDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the programDefinitionDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProgramDefinitionDTO> getProgramDefinition(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProgramDefinition : {}", id);
        Optional<ProgramDefinitionDTO> programDefinitionDTO = programDefinitionService.findOne(id);
        return ResponseUtil.wrapOrNotFound(programDefinitionDTO);
    }

    /**
     * {@code DELETE  /program-definitions/:id} : delete the "id" programDefinition.
     *
     * @param id the id of the programDefinitionDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProgramDefinition(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProgramDefinition : {}", id);
        programDefinitionService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
