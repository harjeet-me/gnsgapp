package org.gnsg.v1.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.repository.MediaArchiveRepository;
import org.gnsg.v1.service.MediaArchiveQueryService;
import org.gnsg.v1.service.MediaArchiveService;
import org.gnsg.v1.service.criteria.MediaArchiveCriteria;
import org.gnsg.v1.service.dto.MediaArchiveDTO;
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
 * REST controller for managing {@link org.gnsg.v1.domain.MediaArchive}.
 */
@RestController
@RequestMapping("/api/media-archives")
public class MediaArchiveResource {

    private static final Logger LOG = LoggerFactory.getLogger(MediaArchiveResource.class);

    private static final String ENTITY_NAME = "mediaArchive";

    @Value("${jhipster.clientApp.name:gnsgapp}")
    private String applicationName;

    private final MediaArchiveService mediaArchiveService;

    private final MediaArchiveRepository mediaArchiveRepository;

    private final MediaArchiveQueryService mediaArchiveQueryService;

    public MediaArchiveResource(
        MediaArchiveService mediaArchiveService,
        MediaArchiveRepository mediaArchiveRepository,
        MediaArchiveQueryService mediaArchiveQueryService
    ) {
        this.mediaArchiveService = mediaArchiveService;
        this.mediaArchiveRepository = mediaArchiveRepository;
        this.mediaArchiveQueryService = mediaArchiveQueryService;
    }

    /**
     * {@code POST  /media-archives} : Create a new mediaArchive.
     *
     * @param mediaArchiveDTO the mediaArchiveDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new mediaArchiveDTO, or with status {@code 400 (Bad Request)} if the mediaArchive has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MediaArchiveDTO> createMediaArchive(@Valid @RequestBody MediaArchiveDTO mediaArchiveDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save MediaArchive : {}", mediaArchiveDTO);
        if (mediaArchiveDTO.getId() != null) {
            throw new BadRequestAlertException("A new mediaArchive cannot already have an ID", ENTITY_NAME, "idexists");
        }
        mediaArchiveDTO = mediaArchiveService.save(mediaArchiveDTO);
        return ResponseEntity.created(new URI("/api/media-archives/" + mediaArchiveDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, mediaArchiveDTO.getId().toString()))
            .body(mediaArchiveDTO);
    }

    /**
     * {@code PUT  /media-archives/:id} : Updates an existing mediaArchive.
     *
     * @param id the id of the mediaArchiveDTO to save.
     * @param mediaArchiveDTO the mediaArchiveDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mediaArchiveDTO,
     * or with status {@code 400 (Bad Request)} if the mediaArchiveDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the mediaArchiveDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MediaArchiveDTO> updateMediaArchive(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MediaArchiveDTO mediaArchiveDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MediaArchive : {}, {}", id, mediaArchiveDTO);
        if (mediaArchiveDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mediaArchiveDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mediaArchiveRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        mediaArchiveDTO = mediaArchiveService.update(mediaArchiveDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mediaArchiveDTO.getId().toString()))
            .body(mediaArchiveDTO);
    }

    /**
     * {@code PATCH  /media-archives/:id} : Partial updates given fields of an existing mediaArchive, field will ignore if it is null
     *
     * @param id the id of the mediaArchiveDTO to save.
     * @param mediaArchiveDTO the mediaArchiveDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mediaArchiveDTO,
     * or with status {@code 400 (Bad Request)} if the mediaArchiveDTO is not valid,
     * or with status {@code 404 (Not Found)} if the mediaArchiveDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the mediaArchiveDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MediaArchiveDTO> partialUpdateMediaArchive(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MediaArchiveDTO mediaArchiveDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update MediaArchive partially : {}, {}", id, mediaArchiveDTO);
        if (mediaArchiveDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mediaArchiveDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mediaArchiveRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MediaArchiveDTO> result = mediaArchiveService.partialUpdate(mediaArchiveDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mediaArchiveDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /media-archives} : get all the Media Archives.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Media Archives in body.
     */
    @GetMapping("")
    public ResponseEntity<List<MediaArchiveDTO>> getAllMediaArchives(
        MediaArchiveCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get MediaArchives by criteria: {}", criteria);

        Page<MediaArchiveDTO> page = mediaArchiveQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /media-archives/count} : count all the mediaArchives.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countMediaArchives(MediaArchiveCriteria criteria) {
        LOG.debug("REST request to count MediaArchives by criteria: {}", criteria);
        return ResponseEntity.ok().body(mediaArchiveQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /media-archives/:id} : get the "id" mediaArchive.
     *
     * @param id the id of the mediaArchiveDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mediaArchiveDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MediaArchiveDTO> getMediaArchive(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MediaArchive : {}", id);
        Optional<MediaArchiveDTO> mediaArchiveDTO = mediaArchiveService.findOne(id);
        return ResponseUtil.wrapOrNotFound(mediaArchiveDTO);
    }

    /**
     * {@code DELETE  /media-archives/:id} : delete the "id" mediaArchive.
     *
     * @param id the id of the mediaArchiveDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMediaArchive(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MediaArchive : {}", id);
        mediaArchiveService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
