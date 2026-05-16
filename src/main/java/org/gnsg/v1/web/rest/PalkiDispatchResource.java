package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.PalkiDispatchRepository;
import org.gnsg.v1.service.PalkiDispatchQueryService;
import org.gnsg.v1.service.PalkiDispatchService;
import org.gnsg.v1.service.criteria.PalkiDispatchCriteria;
import org.gnsg.v1.service.dto.PalkiDispatchDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.PalkiDispatch}.
 */
@RestController
@RequestMapping("/api/palki-dispatches")
public class PalkiDispatchResource {

    private static final Logger LOG = LoggerFactory.getLogger(PalkiDispatchResource.class);

    private static final String ENTITY_NAME = "palkiDispatch";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final PalkiDispatchService palkiDispatchService;

    private final PalkiDispatchRepository palkiDispatchRepository;

    private final PalkiDispatchQueryService palkiDispatchQueryService;

    public PalkiDispatchResource(
        PalkiDispatchService palkiDispatchService,
        PalkiDispatchRepository palkiDispatchRepository,
        PalkiDispatchQueryService palkiDispatchQueryService
    ) {
        this.palkiDispatchService = palkiDispatchService;
        this.palkiDispatchRepository = palkiDispatchRepository;
        this.palkiDispatchQueryService = palkiDispatchQueryService;
    }

    /**
     * {@code POST  /palki-dispatches} : Create a new palkiDispatch.
     *
     * @param palkiDispatchDTO the palkiDispatchDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new palkiDispatchDTO, or with status {@code 400 (Bad Request)} if the palkiDispatch has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<PalkiDispatchDTO> createPalkiDispatch(@Valid @RequestBody PalkiDispatchDTO palkiDispatchDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save PalkiDispatch : {}", palkiDispatchDTO);
        if (palkiDispatchDTO.getId() != null) {
            throw new BadRequestAlertException("A new palkiDispatch cannot already have an ID", ENTITY_NAME, "idexists");
        }
        palkiDispatchDTO = palkiDispatchService.save(palkiDispatchDTO);
        return ResponseEntity.created(new URI("/api/palki-dispatches/" + palkiDispatchDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, palkiDispatchDTO.getId().toString()))
            .body(palkiDispatchDTO);
    }

    /**
     * {@code PUT  /palki-dispatches/:id} : Updates an existing palkiDispatch.
     *
     * @param id the id of the palkiDispatchDTO to save.
     * @param palkiDispatchDTO the palkiDispatchDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated palkiDispatchDTO,
     * or with status {@code 400 (Bad Request)} if the palkiDispatchDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the palkiDispatchDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PalkiDispatchDTO> updatePalkiDispatch(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody PalkiDispatchDTO palkiDispatchDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update PalkiDispatch : {}, {}", id, palkiDispatchDTO);
        if (palkiDispatchDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, palkiDispatchDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!palkiDispatchRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        palkiDispatchDTO = palkiDispatchService.update(palkiDispatchDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, palkiDispatchDTO.getId().toString()))
            .body(palkiDispatchDTO);
    }

    /**
     * {@code PATCH  /palki-dispatches/:id} : Partial updates given fields of an existing palkiDispatch, field will ignore if it is null
     *
     * @param id the id of the palkiDispatchDTO to save.
     * @param palkiDispatchDTO the palkiDispatchDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated palkiDispatchDTO,
     * or with status {@code 400 (Bad Request)} if the palkiDispatchDTO is not valid,
     * or with status {@code 404 (Not Found)} if the palkiDispatchDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the palkiDispatchDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<PalkiDispatchDTO> partialUpdatePalkiDispatch(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody PalkiDispatchDTO palkiDispatchDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update PalkiDispatch partially : {}, {}", id, palkiDispatchDTO);
        if (palkiDispatchDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, palkiDispatchDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!palkiDispatchRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PalkiDispatchDTO> result = palkiDispatchService.partialUpdate(palkiDispatchDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, palkiDispatchDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /palki-dispatches} : get all the Palki Dispatches.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Palki Dispatches in body.
     */
    @GetMapping("")
    public ResponseEntity<List<PalkiDispatchDTO>> getAllPalkiDispatches(
        PalkiDispatchCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get PalkiDispatches by criteria: {}", criteria);

        Page<PalkiDispatchDTO> page = palkiDispatchQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /palki-dispatches/count} : count all the palkiDispatches.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countPalkiDispatches(PalkiDispatchCriteria criteria) {
        LOG.debug("REST request to count PalkiDispatches by criteria: {}", criteria);
        return ResponseEntity.ok().body(palkiDispatchQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /palki-dispatches/:id} : get the "id" palkiDispatch.
     *
     * @param id the id of the palkiDispatchDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the palkiDispatchDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PalkiDispatchDTO> getPalkiDispatch(@PathVariable("id") Long id) {
        LOG.debug("REST request to get PalkiDispatch : {}", id);
        Optional<PalkiDispatchDTO> palkiDispatchDTO = palkiDispatchService.findOne(id);
        return ResponseUtil.wrapOrNotFound(palkiDispatchDTO);
    }

    /**
     * {@code DELETE  /palki-dispatches/:id} : delete the "id" palkiDispatch.
     *
     * @param id the id of the palkiDispatchDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePalkiDispatch(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete PalkiDispatch : {}", id);
        palkiDispatchService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
