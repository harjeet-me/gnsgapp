package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.PaymentLineRepository;
import org.gnsg.v1.service.PaymentLineQueryService;
import org.gnsg.v1.service.PaymentLineService;
import org.gnsg.v1.service.criteria.PaymentLineCriteria;
import org.gnsg.v1.service.dto.PaymentLineDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.PaymentLine}.
 */
@RestController
@RequestMapping("/api/payment-lines")
public class PaymentLineResource {

    private static final Logger LOG = LoggerFactory.getLogger(PaymentLineResource.class);

    private static final String ENTITY_NAME = "paymentLine";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final PaymentLineService paymentLineService;

    private final PaymentLineRepository paymentLineRepository;

    private final PaymentLineQueryService paymentLineQueryService;

    public PaymentLineResource(
        PaymentLineService paymentLineService,
        PaymentLineRepository paymentLineRepository,
        PaymentLineQueryService paymentLineQueryService
    ) {
        this.paymentLineService = paymentLineService;
        this.paymentLineRepository = paymentLineRepository;
        this.paymentLineQueryService = paymentLineQueryService;
    }

    /**
     * {@code POST  /payment-lines} : Create a new paymentLine.
     *
     * @param paymentLineDTO the paymentLineDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new paymentLineDTO, or with status {@code 400 (Bad Request)} if the paymentLine has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<PaymentLineDTO> createPaymentLine(@Valid @RequestBody PaymentLineDTO paymentLineDTO) throws URISyntaxException {
        LOG.debug("REST request to save PaymentLine : {}", paymentLineDTO);
        if (paymentLineDTO.getId() != null) {
            throw new BadRequestAlertException("A new paymentLine cannot already have an ID", ENTITY_NAME, "idexists");
        }
        paymentLineDTO = paymentLineService.save(paymentLineDTO);
        return ResponseEntity.created(new URI("/api/payment-lines/" + paymentLineDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, paymentLineDTO.getId().toString()))
            .body(paymentLineDTO);
    }

    /**
     * {@code PUT  /payment-lines/:id} : Updates an existing paymentLine.
     *
     * @param id the id of the paymentLineDTO to save.
     * @param paymentLineDTO the paymentLineDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated paymentLineDTO,
     * or with status {@code 400 (Bad Request)} if the paymentLineDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the paymentLineDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PaymentLineDTO> updatePaymentLine(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody PaymentLineDTO paymentLineDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update PaymentLine : {}, {}", id, paymentLineDTO);
        if (paymentLineDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, paymentLineDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!paymentLineRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        paymentLineDTO = paymentLineService.update(paymentLineDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, paymentLineDTO.getId().toString()))
            .body(paymentLineDTO);
    }

    /**
     * {@code PATCH  /payment-lines/:id} : Partial updates given fields of an existing paymentLine, field will ignore if it is null
     *
     * @param id the id of the paymentLineDTO to save.
     * @param paymentLineDTO the paymentLineDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated paymentLineDTO,
     * or with status {@code 400 (Bad Request)} if the paymentLineDTO is not valid,
     * or with status {@code 404 (Not Found)} if the paymentLineDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the paymentLineDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<PaymentLineDTO> partialUpdatePaymentLine(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody PaymentLineDTO paymentLineDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update PaymentLine partially : {}, {}", id, paymentLineDTO);
        if (paymentLineDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, paymentLineDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!paymentLineRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PaymentLineDTO> result = paymentLineService.partialUpdate(paymentLineDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, paymentLineDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /payment-lines} : get all the Payment Lines.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Payment Lines in body.
     */
    @GetMapping("")
    public ResponseEntity<List<PaymentLineDTO>> getAllPaymentLines(
        PaymentLineCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get PaymentLines by criteria: {}", criteria);

        Page<PaymentLineDTO> page = paymentLineQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /payment-lines/count} : count all the paymentLines.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countPaymentLines(PaymentLineCriteria criteria) {
        LOG.debug("REST request to count PaymentLines by criteria: {}", criteria);
        return ResponseEntity.ok().body(paymentLineQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /payment-lines/:id} : get the "id" paymentLine.
     *
     * @param id the id of the paymentLineDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the paymentLineDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PaymentLineDTO> getPaymentLine(@PathVariable("id") Long id) {
        LOG.debug("REST request to get PaymentLine : {}", id);
        Optional<PaymentLineDTO> paymentLineDTO = paymentLineService.findOne(id);
        return ResponseUtil.wrapOrNotFound(paymentLineDTO);
    }

    /**
     * {@code DELETE  /payment-lines/:id} : delete the "id" paymentLine.
     *
     * @param id the id of the paymentLineDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePaymentLine(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete PaymentLine : {}", id);
        paymentLineService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
