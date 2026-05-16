package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.TaskChecklistRepository;
import org.gnsg.v1.service.TaskChecklistQueryService;
import org.gnsg.v1.service.TaskChecklistService;
import org.gnsg.v1.service.criteria.TaskChecklistCriteria;
import org.gnsg.v1.service.dto.TaskChecklistDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.TaskChecklist}.
 */
@RestController
@RequestMapping("/api/task-checklists")
public class TaskChecklistResource {

    private static final Logger LOG = LoggerFactory.getLogger(TaskChecklistResource.class);

    private static final String ENTITY_NAME = "taskChecklist";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final TaskChecklistService taskChecklistService;

    private final TaskChecklistRepository taskChecklistRepository;

    private final TaskChecklistQueryService taskChecklistQueryService;

    public TaskChecklistResource(
        TaskChecklistService taskChecklistService,
        TaskChecklistRepository taskChecklistRepository,
        TaskChecklistQueryService taskChecklistQueryService
    ) {
        this.taskChecklistService = taskChecklistService;
        this.taskChecklistRepository = taskChecklistRepository;
        this.taskChecklistQueryService = taskChecklistQueryService;
    }

    /**
     * {@code POST  /task-checklists} : Create a new taskChecklist.
     *
     * @param taskChecklistDTO the taskChecklistDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new taskChecklistDTO, or with status {@code 400 (Bad Request)} if the taskChecklist has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TaskChecklistDTO> createTaskChecklist(@Valid @RequestBody TaskChecklistDTO taskChecklistDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save TaskChecklist : {}", taskChecklistDTO);
        if (taskChecklistDTO.getId() != null) {
            throw new BadRequestAlertException("A new taskChecklist cannot already have an ID", ENTITY_NAME, "idexists");
        }
        taskChecklistDTO = taskChecklistService.save(taskChecklistDTO);
        return ResponseEntity.created(new URI("/api/task-checklists/" + taskChecklistDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, taskChecklistDTO.getId().toString()))
            .body(taskChecklistDTO);
    }

    /**
     * {@code PUT  /task-checklists/:id} : Updates an existing taskChecklist.
     *
     * @param id the id of the taskChecklistDTO to save.
     * @param taskChecklistDTO the taskChecklistDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated taskChecklistDTO,
     * or with status {@code 400 (Bad Request)} if the taskChecklistDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the taskChecklistDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TaskChecklistDTO> updateTaskChecklist(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody TaskChecklistDTO taskChecklistDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update TaskChecklist : {}, {}", id, taskChecklistDTO);
        if (taskChecklistDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, taskChecklistDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!taskChecklistRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        taskChecklistDTO = taskChecklistService.update(taskChecklistDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, taskChecklistDTO.getId().toString()))
            .body(taskChecklistDTO);
    }

    /**
     * {@code PATCH  /task-checklists/:id} : Partial updates given fields of an existing taskChecklist, field will ignore if it is null
     *
     * @param id the id of the taskChecklistDTO to save.
     * @param taskChecklistDTO the taskChecklistDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated taskChecklistDTO,
     * or with status {@code 400 (Bad Request)} if the taskChecklistDTO is not valid,
     * or with status {@code 404 (Not Found)} if the taskChecklistDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the taskChecklistDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TaskChecklistDTO> partialUpdateTaskChecklist(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody TaskChecklistDTO taskChecklistDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update TaskChecklist partially : {}, {}", id, taskChecklistDTO);
        if (taskChecklistDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, taskChecklistDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!taskChecklistRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TaskChecklistDTO> result = taskChecklistService.partialUpdate(taskChecklistDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, taskChecklistDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /task-checklists} : get all the Task Checklists.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Task Checklists in body.
     */
    @GetMapping("")
    public ResponseEntity<List<TaskChecklistDTO>> getAllTaskChecklists(
        TaskChecklistCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get TaskChecklists by criteria: {}", criteria);

        Page<TaskChecklistDTO> page = taskChecklistQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /task-checklists/count} : count all the taskChecklists.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countTaskChecklists(TaskChecklistCriteria criteria) {
        LOG.debug("REST request to count TaskChecklists by criteria: {}", criteria);
        return ResponseEntity.ok().body(taskChecklistQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /task-checklists/:id} : get the "id" taskChecklist.
     *
     * @param id the id of the taskChecklistDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the taskChecklistDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TaskChecklistDTO> getTaskChecklist(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TaskChecklist : {}", id);
        Optional<TaskChecklistDTO> taskChecklistDTO = taskChecklistService.findOne(id);
        return ResponseUtil.wrapOrNotFound(taskChecklistDTO);
    }

    /**
     * {@code DELETE  /task-checklists/:id} : delete the "id" taskChecklist.
     *
     * @param id the id of the taskChecklistDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTaskChecklist(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TaskChecklist : {}", id);
        taskChecklistService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
