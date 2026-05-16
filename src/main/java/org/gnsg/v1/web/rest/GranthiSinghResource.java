package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.GranthiSinghRepository;
import org.gnsg.v1.service.GranthiSinghQueryService;
import org.gnsg.v1.service.GranthiSinghService;
import org.gnsg.v1.service.criteria.GranthiSinghCriteria;
import org.gnsg.v1.service.dto.GranthiSinghDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.GranthiSingh}.
 */
@RestController
@RequestMapping("/api/granthi-singhs")
public class GranthiSinghResource {

    private static final Logger LOG = LoggerFactory.getLogger(GranthiSinghResource.class);

    private static final String ENTITY_NAME = "granthiSingh";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final GranthiSinghService granthiSinghService;

    private final GranthiSinghRepository granthiSinghRepository;

    private final GranthiSinghQueryService granthiSinghQueryService;

    public GranthiSinghResource(
        GranthiSinghService granthiSinghService,
        GranthiSinghRepository granthiSinghRepository,
        GranthiSinghQueryService granthiSinghQueryService
    ) {
        this.granthiSinghService = granthiSinghService;
        this.granthiSinghRepository = granthiSinghRepository;
        this.granthiSinghQueryService = granthiSinghQueryService;
    }

    /**
     * {@code POST  /granthi-singhs} : Create a new granthiSingh.
     *
     * @param granthiSinghDTO the granthiSinghDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new granthiSinghDTO, or with status {@code 400 (Bad Request)} if the granthiSingh has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<GranthiSinghDTO> createGranthiSingh(@Valid @RequestBody GranthiSinghDTO granthiSinghDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save GranthiSingh : {}", granthiSinghDTO);
        if (granthiSinghDTO.getId() != null) {
            throw new BadRequestAlertException("A new granthiSingh cannot already have an ID", ENTITY_NAME, "idexists");
        }
        granthiSinghDTO = granthiSinghService.save(granthiSinghDTO);
        return ResponseEntity.created(new URI("/api/granthi-singhs/" + granthiSinghDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, granthiSinghDTO.getId().toString()))
            .body(granthiSinghDTO);
    }

    /**
     * {@code PUT  /granthi-singhs/:id} : Updates an existing granthiSingh.
     *
     * @param id the id of the granthiSinghDTO to save.
     * @param granthiSinghDTO the granthiSinghDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated granthiSinghDTO,
     * or with status {@code 400 (Bad Request)} if the granthiSinghDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the granthiSinghDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<GranthiSinghDTO> updateGranthiSingh(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody GranthiSinghDTO granthiSinghDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update GranthiSingh : {}, {}", id, granthiSinghDTO);
        if (granthiSinghDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, granthiSinghDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!granthiSinghRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        granthiSinghDTO = granthiSinghService.update(granthiSinghDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, granthiSinghDTO.getId().toString()))
            .body(granthiSinghDTO);
    }

    /**
     * {@code PATCH  /granthi-singhs/:id} : Partial updates given fields of an existing granthiSingh, field will ignore if it is null
     *
     * @param id the id of the granthiSinghDTO to save.
     * @param granthiSinghDTO the granthiSinghDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated granthiSinghDTO,
     * or with status {@code 400 (Bad Request)} if the granthiSinghDTO is not valid,
     * or with status {@code 404 (Not Found)} if the granthiSinghDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the granthiSinghDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<GranthiSinghDTO> partialUpdateGranthiSingh(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody GranthiSinghDTO granthiSinghDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update GranthiSingh partially : {}, {}", id, granthiSinghDTO);
        if (granthiSinghDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, granthiSinghDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!granthiSinghRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<GranthiSinghDTO> result = granthiSinghService.partialUpdate(granthiSinghDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, granthiSinghDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /granthi-singhs} : get all the Granthi Singhs.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Granthi Singhs in body.
     */
    @GetMapping("")
    public ResponseEntity<List<GranthiSinghDTO>> getAllGranthiSinghs(
        GranthiSinghCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get GranthiSinghs by criteria: {}", criteria);

        Page<GranthiSinghDTO> page = granthiSinghQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /granthi-singhs/count} : count all the granthiSinghs.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countGranthiSinghs(GranthiSinghCriteria criteria) {
        LOG.debug("REST request to count GranthiSinghs by criteria: {}", criteria);
        return ResponseEntity.ok().body(granthiSinghQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /granthi-singhs/:id} : get the "id" granthiSingh.
     *
     * @param id the id of the granthiSinghDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the granthiSinghDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<GranthiSinghDTO> getGranthiSingh(@PathVariable("id") Long id) {
        LOG.debug("REST request to get GranthiSingh : {}", id);
        Optional<GranthiSinghDTO> granthiSinghDTO = granthiSinghService.findOne(id);
        return ResponseUtil.wrapOrNotFound(granthiSinghDTO);
    }

    /**
     * {@code DELETE  /granthi-singhs/:id} : delete the "id" granthiSingh.
     *
     * @param id the id of the granthiSinghDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGranthiSingh(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete GranthiSingh : {}", id);
        granthiSinghService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
