package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.PaymentBatchRepository;
import org.gnsg.v1.service.PaymentBatchQueryService;
import org.gnsg.v1.service.PaymentBatchService;
import org.gnsg.v1.service.criteria.PaymentBatchCriteria;
import org.gnsg.v1.service.dto.PaymentBatchDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.PaymentBatch}.
 */
@RestController
@RequestMapping("/api/payment-batches")
public class PaymentBatchResource {

    private static final Logger LOG = LoggerFactory.getLogger(PaymentBatchResource.class);

    private static final String ENTITY_NAME = "paymentBatch";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final PaymentBatchService paymentBatchService;

    private final PaymentBatchRepository paymentBatchRepository;

    private final PaymentBatchQueryService paymentBatchQueryService;

    public PaymentBatchResource(
        PaymentBatchService paymentBatchService,
        PaymentBatchRepository paymentBatchRepository,
        PaymentBatchQueryService paymentBatchQueryService
    ) {
        this.paymentBatchService = paymentBatchService;
        this.paymentBatchRepository = paymentBatchRepository;
        this.paymentBatchQueryService = paymentBatchQueryService;
    }

    /**
     * {@code POST  /payment-batches} : Create a new paymentBatch.
     *
     * @param paymentBatchDTO the paymentBatchDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new paymentBatchDTO, or with status {@code 400 (Bad Request)} if the paymentBatch has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<PaymentBatchDTO> createPaymentBatch(@Valid @RequestBody PaymentBatchDTO paymentBatchDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save PaymentBatch : {}", paymentBatchDTO);
        if (paymentBatchDTO.getId() != null) {
            throw new BadRequestAlertException("A new paymentBatch cannot already have an ID", ENTITY_NAME, "idexists");
        }
        paymentBatchDTO = paymentBatchService.save(paymentBatchDTO);
        return ResponseEntity.created(new URI("/api/payment-batches/" + paymentBatchDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, paymentBatchDTO.getId().toString()))
            .body(paymentBatchDTO);
    }

    /**
     * {@code PUT  /payment-batches/:id} : Updates an existing paymentBatch.
     *
     * @param id the id of the paymentBatchDTO to save.
     * @param paymentBatchDTO the paymentBatchDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated paymentBatchDTO,
     * or with status {@code 400 (Bad Request)} if the paymentBatchDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the paymentBatchDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PaymentBatchDTO> updatePaymentBatch(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody PaymentBatchDTO paymentBatchDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update PaymentBatch : {}, {}", id, paymentBatchDTO);
        if (paymentBatchDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, paymentBatchDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!paymentBatchRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        paymentBatchDTO = paymentBatchService.update(paymentBatchDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, paymentBatchDTO.getId().toString()))
            .body(paymentBatchDTO);
    }

    /**
     * {@code PATCH  /payment-batches/:id} : Partial updates given fields of an existing paymentBatch, field will ignore if it is null
     *
     * @param id the id of the paymentBatchDTO to save.
     * @param paymentBatchDTO the paymentBatchDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated paymentBatchDTO,
     * or with status {@code 400 (Bad Request)} if the paymentBatchDTO is not valid,
     * or with status {@code 404 (Not Found)} if the paymentBatchDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the paymentBatchDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<PaymentBatchDTO> partialUpdatePaymentBatch(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody PaymentBatchDTO paymentBatchDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update PaymentBatch partially : {}, {}", id, paymentBatchDTO);
        if (paymentBatchDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, paymentBatchDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!paymentBatchRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PaymentBatchDTO> result = paymentBatchService.partialUpdate(paymentBatchDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, paymentBatchDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /payment-batches} : get all the Payment Batches.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Payment Batches in body.
     */
    @GetMapping("")
    public ResponseEntity<List<PaymentBatchDTO>> getAllPaymentBatches(
        PaymentBatchCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get PaymentBatches by criteria: {}", criteria);

        Page<PaymentBatchDTO> page = paymentBatchQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /payment-batches/count} : count all the paymentBatches.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countPaymentBatches(PaymentBatchCriteria criteria) {
        LOG.debug("REST request to count PaymentBatches by criteria: {}", criteria);
        return ResponseEntity.ok().body(paymentBatchQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /payment-batches/:id} : get the "id" paymentBatch.
     *
     * @param id the id of the paymentBatchDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the paymentBatchDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PaymentBatchDTO> getPaymentBatch(@PathVariable("id") Long id) {
        LOG.debug("REST request to get PaymentBatch : {}", id);
        Optional<PaymentBatchDTO> paymentBatchDTO = paymentBatchService.findOne(id);
        return ResponseUtil.wrapOrNotFound(paymentBatchDTO);
    }

    /**
     * {@code DELETE  /payment-batches/:id} : delete the "id" paymentBatch.
     *
     * @param id the id of the paymentBatchDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePaymentBatch(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete PaymentBatch : {}", id);
        paymentBatchService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
