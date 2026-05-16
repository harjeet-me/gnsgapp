package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.AnandKarajBookingRepository;
import org.gnsg.v1.service.AnandKarajBookingQueryService;
import org.gnsg.v1.service.AnandKarajBookingService;
import org.gnsg.v1.service.criteria.AnandKarajBookingCriteria;
import org.gnsg.v1.service.dto.AnandKarajBookingDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.AnandKarajBooking}.
 */
@RestController
@RequestMapping("/api/anand-karaj-bookings")
public class AnandKarajBookingResource {

    private static final Logger LOG = LoggerFactory.getLogger(AnandKarajBookingResource.class);

    private static final String ENTITY_NAME = "anandKarajBooking";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final AnandKarajBookingService anandKarajBookingService;

    private final AnandKarajBookingRepository anandKarajBookingRepository;

    private final AnandKarajBookingQueryService anandKarajBookingQueryService;

    public AnandKarajBookingResource(
        AnandKarajBookingService anandKarajBookingService,
        AnandKarajBookingRepository anandKarajBookingRepository,
        AnandKarajBookingQueryService anandKarajBookingQueryService
    ) {
        this.anandKarajBookingService = anandKarajBookingService;
        this.anandKarajBookingRepository = anandKarajBookingRepository;
        this.anandKarajBookingQueryService = anandKarajBookingQueryService;
    }

    /**
     * {@code POST  /anand-karaj-bookings} : Create a new anandKarajBooking.
     *
     * @param anandKarajBookingDTO the anandKarajBookingDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new anandKarajBookingDTO, or with status {@code 400 (Bad Request)} if the anandKarajBooking has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AnandKarajBookingDTO> createAnandKarajBooking(@Valid @RequestBody AnandKarajBookingDTO anandKarajBookingDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save AnandKarajBooking : {}", anandKarajBookingDTO);
        if (anandKarajBookingDTO.getId() != null) {
            throw new BadRequestAlertException("A new anandKarajBooking cannot already have an ID", ENTITY_NAME, "idexists");
        }
        anandKarajBookingDTO = anandKarajBookingService.save(anandKarajBookingDTO);
        return ResponseEntity.created(new URI("/api/anand-karaj-bookings/" + anandKarajBookingDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, anandKarajBookingDTO.getId().toString()))
            .body(anandKarajBookingDTO);
    }

    /**
     * {@code PUT  /anand-karaj-bookings/:id} : Updates an existing anandKarajBooking.
     *
     * @param id the id of the anandKarajBookingDTO to save.
     * @param anandKarajBookingDTO the anandKarajBookingDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated anandKarajBookingDTO,
     * or with status {@code 400 (Bad Request)} if the anandKarajBookingDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the anandKarajBookingDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AnandKarajBookingDTO> updateAnandKarajBooking(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody AnandKarajBookingDTO anandKarajBookingDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update AnandKarajBooking : {}, {}", id, anandKarajBookingDTO);
        if (anandKarajBookingDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, anandKarajBookingDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!anandKarajBookingRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        anandKarajBookingDTO = anandKarajBookingService.update(anandKarajBookingDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, anandKarajBookingDTO.getId().toString()))
            .body(anandKarajBookingDTO);
    }

    /**
     * {@code PATCH  /anand-karaj-bookings/:id} : Partial updates given fields of an existing anandKarajBooking, field will ignore if it is null
     *
     * @param id the id of the anandKarajBookingDTO to save.
     * @param anandKarajBookingDTO the anandKarajBookingDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated anandKarajBookingDTO,
     * or with status {@code 400 (Bad Request)} if the anandKarajBookingDTO is not valid,
     * or with status {@code 404 (Not Found)} if the anandKarajBookingDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the anandKarajBookingDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AnandKarajBookingDTO> partialUpdateAnandKarajBooking(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody AnandKarajBookingDTO anandKarajBookingDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update AnandKarajBooking partially : {}, {}", id, anandKarajBookingDTO);
        if (anandKarajBookingDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, anandKarajBookingDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!anandKarajBookingRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AnandKarajBookingDTO> result = anandKarajBookingService.partialUpdate(anandKarajBookingDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, anandKarajBookingDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /anand-karaj-bookings} : get all the Anand Karaj Bookings.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Anand Karaj Bookings in body.
     */
    @GetMapping("")
    public ResponseEntity<List<AnandKarajBookingDTO>> getAllAnandKarajBookings(
        AnandKarajBookingCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get AnandKarajBookings by criteria: {}", criteria);

        Page<AnandKarajBookingDTO> page = anandKarajBookingQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /anand-karaj-bookings/count} : count all the anandKarajBookings.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countAnandKarajBookings(AnandKarajBookingCriteria criteria) {
        LOG.debug("REST request to count AnandKarajBookings by criteria: {}", criteria);
        return ResponseEntity.ok().body(anandKarajBookingQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /anand-karaj-bookings/:id} : get the "id" anandKarajBooking.
     *
     * @param id the id of the anandKarajBookingDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the anandKarajBookingDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AnandKarajBookingDTO> getAnandKarajBooking(@PathVariable("id") Long id) {
        LOG.debug("REST request to get AnandKarajBooking : {}", id);
        Optional<AnandKarajBookingDTO> anandKarajBookingDTO = anandKarajBookingService.findOne(id);
        return ResponseUtil.wrapOrNotFound(anandKarajBookingDTO);
    }

    /**
     * {@code DELETE  /anand-karaj-bookings/:id} : delete the "id" anandKarajBooking.
     *
     * @param id the id of the anandKarajBookingDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAnandKarajBooking(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete AnandKarajBooking : {}", id);
        anandKarajBookingService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
