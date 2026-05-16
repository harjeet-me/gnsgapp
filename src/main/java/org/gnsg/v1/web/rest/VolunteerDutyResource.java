package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.VolunteerDutyRepository;
import org.gnsg.v1.service.VolunteerDutyQueryService;
import org.gnsg.v1.service.VolunteerDutyService;
import org.gnsg.v1.service.criteria.VolunteerDutyCriteria;
import org.gnsg.v1.service.dto.VolunteerDutyDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.VolunteerDuty}.
 */
@RestController
@RequestMapping("/api/volunteer-duties")
public class VolunteerDutyResource {

    private static final Logger LOG = LoggerFactory.getLogger(VolunteerDutyResource.class);

    private static final String ENTITY_NAME = "volunteerDuty";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final VolunteerDutyService volunteerDutyService;

    private final VolunteerDutyRepository volunteerDutyRepository;

    private final VolunteerDutyQueryService volunteerDutyQueryService;

    public VolunteerDutyResource(
        VolunteerDutyService volunteerDutyService,
        VolunteerDutyRepository volunteerDutyRepository,
        VolunteerDutyQueryService volunteerDutyQueryService
    ) {
        this.volunteerDutyService = volunteerDutyService;
        this.volunteerDutyRepository = volunteerDutyRepository;
        this.volunteerDutyQueryService = volunteerDutyQueryService;
    }

    /**
     * {@code POST  /volunteer-duties} : Create a new volunteerDuty.
     *
     * @param volunteerDutyDTO the volunteerDutyDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new volunteerDutyDTO, or with status {@code 400 (Bad Request)} if the volunteerDuty has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<VolunteerDutyDTO> createVolunteerDuty(@Valid @RequestBody VolunteerDutyDTO volunteerDutyDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save VolunteerDuty : {}", volunteerDutyDTO);
        if (volunteerDutyDTO.getId() != null) {
            throw new BadRequestAlertException("A new volunteerDuty cannot already have an ID", ENTITY_NAME, "idexists");
        }
        volunteerDutyDTO = volunteerDutyService.save(volunteerDutyDTO);
        return ResponseEntity.created(new URI("/api/volunteer-duties/" + volunteerDutyDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, volunteerDutyDTO.getId().toString()))
            .body(volunteerDutyDTO);
    }

    /**
     * {@code PUT  /volunteer-duties/:id} : Updates an existing volunteerDuty.
     *
     * @param id the id of the volunteerDutyDTO to save.
     * @param volunteerDutyDTO the volunteerDutyDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated volunteerDutyDTO,
     * or with status {@code 400 (Bad Request)} if the volunteerDutyDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the volunteerDutyDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<VolunteerDutyDTO> updateVolunteerDuty(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody VolunteerDutyDTO volunteerDutyDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update VolunteerDuty : {}, {}", id, volunteerDutyDTO);
        if (volunteerDutyDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, volunteerDutyDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!volunteerDutyRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        volunteerDutyDTO = volunteerDutyService.update(volunteerDutyDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, volunteerDutyDTO.getId().toString()))
            .body(volunteerDutyDTO);
    }

    /**
     * {@code PATCH  /volunteer-duties/:id} : Partial updates given fields of an existing volunteerDuty, field will ignore if it is null
     *
     * @param id the id of the volunteerDutyDTO to save.
     * @param volunteerDutyDTO the volunteerDutyDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated volunteerDutyDTO,
     * or with status {@code 400 (Bad Request)} if the volunteerDutyDTO is not valid,
     * or with status {@code 404 (Not Found)} if the volunteerDutyDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the volunteerDutyDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<VolunteerDutyDTO> partialUpdateVolunteerDuty(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody VolunteerDutyDTO volunteerDutyDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update VolunteerDuty partially : {}, {}", id, volunteerDutyDTO);
        if (volunteerDutyDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, volunteerDutyDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!volunteerDutyRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<VolunteerDutyDTO> result = volunteerDutyService.partialUpdate(volunteerDutyDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, volunteerDutyDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /volunteer-duties} : get all the Volunteer Duties.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Volunteer Duties in body.
     */
    @GetMapping("")
    public ResponseEntity<List<VolunteerDutyDTO>> getAllVolunteerDuties(
        VolunteerDutyCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get VolunteerDuties by criteria: {}", criteria);

        Page<VolunteerDutyDTO> page = volunteerDutyQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /volunteer-duties/count} : count all the volunteerDuties.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countVolunteerDuties(VolunteerDutyCriteria criteria) {
        LOG.debug("REST request to count VolunteerDuties by criteria: {}", criteria);
        return ResponseEntity.ok().body(volunteerDutyQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /volunteer-duties/:id} : get the "id" volunteerDuty.
     *
     * @param id the id of the volunteerDutyDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the volunteerDutyDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<VolunteerDutyDTO> getVolunteerDuty(@PathVariable("id") Long id) {
        LOG.debug("REST request to get VolunteerDuty : {}", id);
        Optional<VolunteerDutyDTO> volunteerDutyDTO = volunteerDutyService.findOne(id);
        return ResponseUtil.wrapOrNotFound(volunteerDutyDTO);
    }

    /**
     * {@code DELETE  /volunteer-duties/:id} : delete the "id" volunteerDuty.
     *
     * @param id the id of the volunteerDutyDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVolunteerDuty(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete VolunteerDuty : {}", id);
        volunteerDutyService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
