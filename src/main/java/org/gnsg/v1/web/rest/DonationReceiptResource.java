package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.DonationReceiptRepository;
import org.gnsg.v1.service.DonationReceiptQueryService;
import org.gnsg.v1.service.DonationReceiptService;
import org.gnsg.v1.service.criteria.DonationReceiptCriteria;
import org.gnsg.v1.service.dto.DonationReceiptDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.DonationReceipt}.
 */
@RestController
@RequestMapping("/api/donation-receipts")
public class DonationReceiptResource {

    private static final Logger LOG = LoggerFactory.getLogger(DonationReceiptResource.class);

    private static final String ENTITY_NAME = "donationReceipt";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final DonationReceiptService donationReceiptService;

    private final DonationReceiptRepository donationReceiptRepository;

    private final DonationReceiptQueryService donationReceiptQueryService;

    public DonationReceiptResource(
        DonationReceiptService donationReceiptService,
        DonationReceiptRepository donationReceiptRepository,
        DonationReceiptQueryService donationReceiptQueryService
    ) {
        this.donationReceiptService = donationReceiptService;
        this.donationReceiptRepository = donationReceiptRepository;
        this.donationReceiptQueryService = donationReceiptQueryService;
    }

    /**
     * {@code POST  /donation-receipts} : Create a new donationReceipt.
     *
     * @param donationReceiptDTO the donationReceiptDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new donationReceiptDTO, or with status {@code 400 (Bad Request)} if the donationReceipt has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DonationReceiptDTO> createDonationReceipt(@Valid @RequestBody DonationReceiptDTO donationReceiptDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save DonationReceipt : {}", donationReceiptDTO);
        if (donationReceiptDTO.getId() != null) {
            throw new BadRequestAlertException("A new donationReceipt cannot already have an ID", ENTITY_NAME, "idexists");
        }
        donationReceiptDTO = donationReceiptService.save(donationReceiptDTO);
        return ResponseEntity.created(new URI("/api/donation-receipts/" + donationReceiptDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, donationReceiptDTO.getId().toString()))
            .body(donationReceiptDTO);
    }

    /**
     * {@code PUT  /donation-receipts/:id} : Updates an existing donationReceipt.
     *
     * @param id the id of the donationReceiptDTO to save.
     * @param donationReceiptDTO the donationReceiptDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated donationReceiptDTO,
     * or with status {@code 400 (Bad Request)} if the donationReceiptDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the donationReceiptDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DonationReceiptDTO> updateDonationReceipt(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody DonationReceiptDTO donationReceiptDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DonationReceipt : {}, {}", id, donationReceiptDTO);
        if (donationReceiptDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, donationReceiptDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!donationReceiptRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        donationReceiptDTO = donationReceiptService.update(donationReceiptDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, donationReceiptDTO.getId().toString()))
            .body(donationReceiptDTO);
    }

    /**
     * {@code PATCH  /donation-receipts/:id} : Partial updates given fields of an existing donationReceipt, field will ignore if it is null
     *
     * @param id the id of the donationReceiptDTO to save.
     * @param donationReceiptDTO the donationReceiptDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated donationReceiptDTO,
     * or with status {@code 400 (Bad Request)} if the donationReceiptDTO is not valid,
     * or with status {@code 404 (Not Found)} if the donationReceiptDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the donationReceiptDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DonationReceiptDTO> partialUpdateDonationReceipt(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody DonationReceiptDTO donationReceiptDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update DonationReceipt partially : {}, {}", id, donationReceiptDTO);
        if (donationReceiptDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, donationReceiptDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!donationReceiptRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DonationReceiptDTO> result = donationReceiptService.partialUpdate(donationReceiptDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, donationReceiptDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /donation-receipts} : get all the Donation Receipts.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Donation Receipts in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DonationReceiptDTO>> getAllDonationReceipts(
        DonationReceiptCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get DonationReceipts by criteria: {}", criteria);

        Page<DonationReceiptDTO> page = donationReceiptQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /donation-receipts/count} : count all the donationReceipts.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countDonationReceipts(DonationReceiptCriteria criteria) {
        LOG.debug("REST request to count DonationReceipts by criteria: {}", criteria);
        return ResponseEntity.ok().body(donationReceiptQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /donation-receipts/:id} : get the "id" donationReceipt.
     *
     * @param id the id of the donationReceiptDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the donationReceiptDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DonationReceiptDTO> getDonationReceipt(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DonationReceipt : {}", id);
        Optional<DonationReceiptDTO> donationReceiptDTO = donationReceiptService.findOne(id);
        return ResponseUtil.wrapOrNotFound(donationReceiptDTO);
    }

    /**
     * {@code DELETE  /donation-receipts/:id} : delete the "id" donationReceipt.
     *
     * @param id the id of the donationReceiptDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDonationReceipt(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DonationReceipt : {}", id);
        donationReceiptService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
