package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.MessageLogRepository;
import org.gnsg.v1.service.MessageLogQueryService;
import org.gnsg.v1.service.MessageLogService;
import org.gnsg.v1.service.criteria.MessageLogCriteria;
import org.gnsg.v1.service.dto.MessageLogDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.MessageLog}.
 */
@RestController
@RequestMapping("/api/message-logs")
public class MessageLogResource {

    private static final Logger LOG = LoggerFactory.getLogger(MessageLogResource.class);

    private static final String ENTITY_NAME = "messageLog";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final MessageLogService messageLogService;

    private final MessageLogRepository messageLogRepository;

    private final MessageLogQueryService messageLogQueryService;

    public MessageLogResource(
        MessageLogService messageLogService,
        MessageLogRepository messageLogRepository,
        MessageLogQueryService messageLogQueryService
    ) {
        this.messageLogService = messageLogService;
        this.messageLogRepository = messageLogRepository;
        this.messageLogQueryService = messageLogQueryService;
    }

    /**
     * {@code POST  /message-logs} : Create a new messageLog.
     *
     * @param messageLogDTO the messageLogDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new messageLogDTO, or with status {@code 400 (Bad Request)} if the messageLog has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MessageLogDTO> createMessageLog(@Valid @RequestBody MessageLogDTO messageLogDTO) throws URISyntaxException {
        LOG.debug("REST request to save MessageLog : {}", messageLogDTO);
        if (messageLogDTO.getId() != null) {
            throw new BadRequestAlertException("A new messageLog cannot already have an ID", ENTITY_NAME, "idexists");
        }
        messageLogDTO = messageLogService.save(messageLogDTO);
        return ResponseEntity.created(new URI("/api/message-logs/" + messageLogDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, messageLogDTO.getId().toString()))
            .body(messageLogDTO);
    }

    /**
     * {@code PUT  /message-logs/:id} : Updates an existing messageLog.
     *
     * @param id the id of the messageLogDTO to save.
     * @param messageLogDTO the messageLogDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated messageLogDTO,
     * or with status {@code 400 (Bad Request)} if the messageLogDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the messageLogDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MessageLogDTO> updateMessageLog(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MessageLogDTO messageLogDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MessageLog : {}, {}", id, messageLogDTO);
        if (messageLogDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, messageLogDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!messageLogRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        messageLogDTO = messageLogService.update(messageLogDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, messageLogDTO.getId().toString()))
            .body(messageLogDTO);
    }

    /**
     * {@code PATCH  /message-logs/:id} : Partial updates given fields of an existing messageLog, field will ignore if it is null
     *
     * @param id the id of the messageLogDTO to save.
     * @param messageLogDTO the messageLogDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated messageLogDTO,
     * or with status {@code 400 (Bad Request)} if the messageLogDTO is not valid,
     * or with status {@code 404 (Not Found)} if the messageLogDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the messageLogDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MessageLogDTO> partialUpdateMessageLog(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MessageLogDTO messageLogDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update MessageLog partially : {}, {}", id, messageLogDTO);
        if (messageLogDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, messageLogDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!messageLogRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MessageLogDTO> result = messageLogService.partialUpdate(messageLogDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, messageLogDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /message-logs} : get all the Message Logs.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Message Logs in body.
     */
    @GetMapping("")
    public ResponseEntity<List<MessageLogDTO>> getAllMessageLogs(
        MessageLogCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get MessageLogs by criteria: {}", criteria);

        Page<MessageLogDTO> page = messageLogQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /message-logs/count} : count all the messageLogs.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countMessageLogs(MessageLogCriteria criteria) {
        LOG.debug("REST request to count MessageLogs by criteria: {}", criteria);
        return ResponseEntity.ok().body(messageLogQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /message-logs/:id} : get the "id" messageLog.
     *
     * @param id the id of the messageLogDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the messageLogDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MessageLogDTO> getMessageLog(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MessageLog : {}", id);
        Optional<MessageLogDTO> messageLogDTO = messageLogService.findOne(id);
        return ResponseUtil.wrapOrNotFound(messageLogDTO);
    }

    /**
     * {@code DELETE  /message-logs/:id} : delete the "id" messageLog.
     *
     * @param id the id of the messageLogDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMessageLog(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MessageLog : {}", id);
        messageLogService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
