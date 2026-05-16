package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.GranthiPortalPreferenceRepository;
import org.gnsg.v1.service.GranthiPortalPreferenceQueryService;
import org.gnsg.v1.service.GranthiPortalPreferenceService;
import org.gnsg.v1.service.criteria.GranthiPortalPreferenceCriteria;
import org.gnsg.v1.service.dto.GranthiPortalPreferenceDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.GranthiPortalPreference}.
 */
@RestController
@RequestMapping("/api/granthi-portal-preferences")
public class GranthiPortalPreferenceResource {

    private static final Logger LOG = LoggerFactory.getLogger(GranthiPortalPreferenceResource.class);

    private static final String ENTITY_NAME = "granthiPortalPreference";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final GranthiPortalPreferenceService granthiPortalPreferenceService;

    private final GranthiPortalPreferenceRepository granthiPortalPreferenceRepository;

    private final GranthiPortalPreferenceQueryService granthiPortalPreferenceQueryService;

    public GranthiPortalPreferenceResource(
        GranthiPortalPreferenceService granthiPortalPreferenceService,
        GranthiPortalPreferenceRepository granthiPortalPreferenceRepository,
        GranthiPortalPreferenceQueryService granthiPortalPreferenceQueryService
    ) {
        this.granthiPortalPreferenceService = granthiPortalPreferenceService;
        this.granthiPortalPreferenceRepository = granthiPortalPreferenceRepository;
        this.granthiPortalPreferenceQueryService = granthiPortalPreferenceQueryService;
    }

    /**
     * {@code POST  /granthi-portal-preferences} : Create a new granthiPortalPreference.
     *
     * @param granthiPortalPreferenceDTO the granthiPortalPreferenceDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new granthiPortalPreferenceDTO, or with status {@code 400 (Bad Request)} if the granthiPortalPreference has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<GranthiPortalPreferenceDTO> createGranthiPortalPreference(
        @Valid @RequestBody GranthiPortalPreferenceDTO granthiPortalPreferenceDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save GranthiPortalPreference : {}", granthiPortalPreferenceDTO);
        if (granthiPortalPreferenceDTO.getId() != null) {
            throw new BadRequestAlertException("A new granthiPortalPreference cannot already have an ID", ENTITY_NAME, "idexists");
        }
        granthiPortalPreferenceDTO = granthiPortalPreferenceService.save(granthiPortalPreferenceDTO);
        return ResponseEntity.created(new URI("/api/granthi-portal-preferences/" + granthiPortalPreferenceDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, granthiPortalPreferenceDTO.getId().toString())
            )
            .body(granthiPortalPreferenceDTO);
    }

    /**
     * {@code PUT  /granthi-portal-preferences/:id} : Updates an existing granthiPortalPreference.
     *
     * @param id the id of the granthiPortalPreferenceDTO to save.
     * @param granthiPortalPreferenceDTO the granthiPortalPreferenceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated granthiPortalPreferenceDTO,
     * or with status {@code 400 (Bad Request)} if the granthiPortalPreferenceDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the granthiPortalPreferenceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<GranthiPortalPreferenceDTO> updateGranthiPortalPreference(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody GranthiPortalPreferenceDTO granthiPortalPreferenceDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update GranthiPortalPreference : {}, {}", id, granthiPortalPreferenceDTO);
        if (granthiPortalPreferenceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, granthiPortalPreferenceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!granthiPortalPreferenceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        granthiPortalPreferenceDTO = granthiPortalPreferenceService.update(granthiPortalPreferenceDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, granthiPortalPreferenceDTO.getId().toString()))
            .body(granthiPortalPreferenceDTO);
    }

    /**
     * {@code PATCH  /granthi-portal-preferences/:id} : Partial updates given fields of an existing granthiPortalPreference, field will ignore if it is null
     *
     * @param id the id of the granthiPortalPreferenceDTO to save.
     * @param granthiPortalPreferenceDTO the granthiPortalPreferenceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated granthiPortalPreferenceDTO,
     * or with status {@code 400 (Bad Request)} if the granthiPortalPreferenceDTO is not valid,
     * or with status {@code 404 (Not Found)} if the granthiPortalPreferenceDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the granthiPortalPreferenceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<GranthiPortalPreferenceDTO> partialUpdateGranthiPortalPreference(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody GranthiPortalPreferenceDTO granthiPortalPreferenceDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update GranthiPortalPreference partially : {}, {}", id, granthiPortalPreferenceDTO);
        if (granthiPortalPreferenceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, granthiPortalPreferenceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!granthiPortalPreferenceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<GranthiPortalPreferenceDTO> result = granthiPortalPreferenceService.partialUpdate(granthiPortalPreferenceDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, granthiPortalPreferenceDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /granthi-portal-preferences} : get all the Granthi Portal Preferences.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Granthi Portal Preferences in body.
     */
    @GetMapping("")
    public ResponseEntity<List<GranthiPortalPreferenceDTO>> getAllGranthiPortalPreferences(
        GranthiPortalPreferenceCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get GranthiPortalPreferences by criteria: {}", criteria);

        Page<GranthiPortalPreferenceDTO> page = granthiPortalPreferenceQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /granthi-portal-preferences/count} : count all the granthiPortalPreferences.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countGranthiPortalPreferences(GranthiPortalPreferenceCriteria criteria) {
        LOG.debug("REST request to count GranthiPortalPreferences by criteria: {}", criteria);
        return ResponseEntity.ok().body(granthiPortalPreferenceQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /granthi-portal-preferences/:id} : get the "id" granthiPortalPreference.
     *
     * @param id the id of the granthiPortalPreferenceDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the granthiPortalPreferenceDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<GranthiPortalPreferenceDTO> getGranthiPortalPreference(@PathVariable("id") Long id) {
        LOG.debug("REST request to get GranthiPortalPreference : {}", id);
        Optional<GranthiPortalPreferenceDTO> granthiPortalPreferenceDTO = granthiPortalPreferenceService.findOne(id);
        return ResponseUtil.wrapOrNotFound(granthiPortalPreferenceDTO);
    }

    /**
     * {@code DELETE  /granthi-portal-preferences/:id} : delete the "id" granthiPortalPreference.
     *
     * @param id the id of the granthiPortalPreferenceDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGranthiPortalPreference(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete GranthiPortalPreference : {}", id);
        granthiPortalPreferenceService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
