package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.MediaArchiveAsserts.*;
import static org.gnsg.v1.web.rest.TestUtil.createUpdateProxyForBean;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.gnsg.v1.IntegrationTest;
import org.gnsg.v1.domain.MediaArchive;
import org.gnsg.v1.domain.enumeration.UploadableMediaType;
import org.gnsg.v1.repository.MediaArchiveRepository;
import org.gnsg.v1.service.dto.MediaArchiveDTO;
import org.gnsg.v1.service.mapper.MediaArchiveMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link MediaArchiveResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MediaArchiveResourceIT {

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final UploadableMediaType DEFAULT_UPLOADABLE_MEDIA_TYPE = UploadableMediaType.PHOTO;
    private static final UploadableMediaType UPDATED_UPLOADABLE_MEDIA_TYPE = UploadableMediaType.VIDEO;

    private static final LocalDate DEFAULT_MEDIA_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_MEDIA_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_MEDIA_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_REFERENCE_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_REFERENCE_NO = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_NO = "BBBBBBBBBB";

    private static final String DEFAULT_FILE_URL = "AAAAAAAAAA";
    private static final String UPDATED_FILE_URL = "BBBBBBBBBB";

    private static final String DEFAULT_THUMBNAIL_URL = "AAAAAAAAAA";
    private static final String UPDATED_THUMBNAIL_URL = "BBBBBBBBBB";

    private static final String DEFAULT_SPEAKER_OR_JATHA_NAME = "AAAAAAAAAA";
    private static final String UPDATED_SPEAKER_OR_JATHA_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_TAGS = "AAAAAAAAAA";
    private static final String UPDATED_TAGS = "BBBBBBBBBB";

    private static final Boolean DEFAULT_PUBLISHED = false;
    private static final Boolean UPDATED_PUBLISHED = true;

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/media-archives";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MediaArchiveRepository mediaArchiveRepository;

    @Autowired
    private MediaArchiveMapper mediaArchiveMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMediaArchiveMockMvc;

    private MediaArchive mediaArchive;

    private MediaArchive insertedMediaArchive;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MediaArchive createEntity() {
        return new MediaArchive()
            .title(DEFAULT_TITLE)
            .uploadableMediaType(DEFAULT_UPLOADABLE_MEDIA_TYPE)
            .mediaDate(DEFAULT_MEDIA_DATE)
            .referenceType(DEFAULT_REFERENCE_TYPE)
            .referenceNo(DEFAULT_REFERENCE_NO)
            .fileUrl(DEFAULT_FILE_URL)
            .thumbnailUrl(DEFAULT_THUMBNAIL_URL)
            .speakerOrJathaName(DEFAULT_SPEAKER_OR_JATHA_NAME)
            .description(DEFAULT_DESCRIPTION)
            .tags(DEFAULT_TAGS)
            .published(DEFAULT_PUBLISHED)
            .createdDate(DEFAULT_CREATED_DATE)
            .createdBy(DEFAULT_CREATED_BY);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MediaArchive createUpdatedEntity() {
        return new MediaArchive()
            .title(UPDATED_TITLE)
            .uploadableMediaType(UPDATED_UPLOADABLE_MEDIA_TYPE)
            .mediaDate(UPDATED_MEDIA_DATE)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .fileUrl(UPDATED_FILE_URL)
            .thumbnailUrl(UPDATED_THUMBNAIL_URL)
            .speakerOrJathaName(UPDATED_SPEAKER_OR_JATHA_NAME)
            .description(UPDATED_DESCRIPTION)
            .tags(UPDATED_TAGS)
            .published(UPDATED_PUBLISHED)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
    }

    @BeforeEach
    void initTest() {
        mediaArchive = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMediaArchive != null) {
            mediaArchiveRepository.delete(insertedMediaArchive);
            insertedMediaArchive = null;
        }
    }

    @Test
    @Transactional
    void createMediaArchive() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MediaArchive
        MediaArchiveDTO mediaArchiveDTO = mediaArchiveMapper.toDto(mediaArchive);
        var returnedMediaArchiveDTO = om.readValue(
            restMediaArchiveMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mediaArchiveDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MediaArchiveDTO.class
        );

        // Validate the MediaArchive in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMediaArchive = mediaArchiveMapper.toEntity(returnedMediaArchiveDTO);
        assertMediaArchiveUpdatableFieldsEquals(returnedMediaArchive, getPersistedMediaArchive(returnedMediaArchive));

        insertedMediaArchive = returnedMediaArchive;
    }

    @Test
    @Transactional
    void createMediaArchiveWithExistingId() throws Exception {
        // Create the MediaArchive with an existing ID
        mediaArchive.setId(1L);
        MediaArchiveDTO mediaArchiveDTO = mediaArchiveMapper.toDto(mediaArchive);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMediaArchiveMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mediaArchiveDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MediaArchive in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkTitleIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        mediaArchive.setTitle(null);

        // Create the MediaArchive, which fails.
        MediaArchiveDTO mediaArchiveDTO = mediaArchiveMapper.toDto(mediaArchive);

        restMediaArchiveMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mediaArchiveDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkUploadableMediaTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        mediaArchive.setUploadableMediaType(null);

        // Create the MediaArchive, which fails.
        MediaArchiveDTO mediaArchiveDTO = mediaArchiveMapper.toDto(mediaArchive);

        restMediaArchiveMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mediaArchiveDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMediaArchives() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList
        restMediaArchiveMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(mediaArchive.getId().intValue())))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].uploadableMediaType").value(hasItem(DEFAULT_UPLOADABLE_MEDIA_TYPE.toString())))
            .andExpect(jsonPath("$.[*].mediaDate").value(hasItem(DEFAULT_MEDIA_DATE.toString())))
            .andExpect(jsonPath("$.[*].referenceType").value(hasItem(DEFAULT_REFERENCE_TYPE)))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].fileUrl").value(hasItem(DEFAULT_FILE_URL)))
            .andExpect(jsonPath("$.[*].thumbnailUrl").value(hasItem(DEFAULT_THUMBNAIL_URL)))
            .andExpect(jsonPath("$.[*].speakerOrJathaName").value(hasItem(DEFAULT_SPEAKER_OR_JATHA_NAME)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].tags").value(hasItem(DEFAULT_TAGS)))
            .andExpect(jsonPath("$.[*].published").value(hasItem(DEFAULT_PUBLISHED)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));
    }

    @Test
    @Transactional
    void getMediaArchive() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get the mediaArchive
        restMediaArchiveMockMvc
            .perform(get(ENTITY_API_URL_ID, mediaArchive.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(mediaArchive.getId().intValue()))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE))
            .andExpect(jsonPath("$.uploadableMediaType").value(DEFAULT_UPLOADABLE_MEDIA_TYPE.toString()))
            .andExpect(jsonPath("$.mediaDate").value(DEFAULT_MEDIA_DATE.toString()))
            .andExpect(jsonPath("$.referenceType").value(DEFAULT_REFERENCE_TYPE))
            .andExpect(jsonPath("$.referenceNo").value(DEFAULT_REFERENCE_NO))
            .andExpect(jsonPath("$.fileUrl").value(DEFAULT_FILE_URL))
            .andExpect(jsonPath("$.thumbnailUrl").value(DEFAULT_THUMBNAIL_URL))
            .andExpect(jsonPath("$.speakerOrJathaName").value(DEFAULT_SPEAKER_OR_JATHA_NAME))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.tags").value(DEFAULT_TAGS))
            .andExpect(jsonPath("$.published").value(DEFAULT_PUBLISHED))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY));
    }

    @Test
    @Transactional
    void getMediaArchivesByIdFiltering() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        Long id = mediaArchive.getId();

        defaultMediaArchiveFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMediaArchiveFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMediaArchiveFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByTitleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where title equals to
        defaultMediaArchiveFiltering("title.equals=" + DEFAULT_TITLE, "title.equals=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByTitleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where title in
        defaultMediaArchiveFiltering("title.in=" + DEFAULT_TITLE + "," + UPDATED_TITLE, "title.in=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByTitleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where title is not null
        defaultMediaArchiveFiltering("title.specified=true", "title.specified=false");
    }

    @Test
    @Transactional
    void getAllMediaArchivesByTitleContainsSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where title contains
        defaultMediaArchiveFiltering("title.contains=" + DEFAULT_TITLE, "title.contains=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByTitleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where title does not contain
        defaultMediaArchiveFiltering("title.doesNotContain=" + UPDATED_TITLE, "title.doesNotContain=" + DEFAULT_TITLE);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByUploadableMediaTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where uploadableMediaType equals to
        defaultMediaArchiveFiltering(
            "uploadableMediaType.equals=" + DEFAULT_UPLOADABLE_MEDIA_TYPE,
            "uploadableMediaType.equals=" + UPDATED_UPLOADABLE_MEDIA_TYPE
        );
    }

    @Test
    @Transactional
    void getAllMediaArchivesByUploadableMediaTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where uploadableMediaType in
        defaultMediaArchiveFiltering(
            "uploadableMediaType.in=" + DEFAULT_UPLOADABLE_MEDIA_TYPE + "," + UPDATED_UPLOADABLE_MEDIA_TYPE,
            "uploadableMediaType.in=" + UPDATED_UPLOADABLE_MEDIA_TYPE
        );
    }

    @Test
    @Transactional
    void getAllMediaArchivesByUploadableMediaTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where uploadableMediaType is not null
        defaultMediaArchiveFiltering("uploadableMediaType.specified=true", "uploadableMediaType.specified=false");
    }

    @Test
    @Transactional
    void getAllMediaArchivesByMediaDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where mediaDate equals to
        defaultMediaArchiveFiltering("mediaDate.equals=" + DEFAULT_MEDIA_DATE, "mediaDate.equals=" + UPDATED_MEDIA_DATE);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByMediaDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where mediaDate in
        defaultMediaArchiveFiltering("mediaDate.in=" + DEFAULT_MEDIA_DATE + "," + UPDATED_MEDIA_DATE, "mediaDate.in=" + UPDATED_MEDIA_DATE);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByMediaDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where mediaDate is not null
        defaultMediaArchiveFiltering("mediaDate.specified=true", "mediaDate.specified=false");
    }

    @Test
    @Transactional
    void getAllMediaArchivesByMediaDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where mediaDate is greater than or equal to
        defaultMediaArchiveFiltering(
            "mediaDate.greaterThanOrEqual=" + DEFAULT_MEDIA_DATE,
            "mediaDate.greaterThanOrEqual=" + UPDATED_MEDIA_DATE
        );
    }

    @Test
    @Transactional
    void getAllMediaArchivesByMediaDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where mediaDate is less than or equal to
        defaultMediaArchiveFiltering("mediaDate.lessThanOrEqual=" + DEFAULT_MEDIA_DATE, "mediaDate.lessThanOrEqual=" + SMALLER_MEDIA_DATE);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByMediaDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where mediaDate is less than
        defaultMediaArchiveFiltering("mediaDate.lessThan=" + UPDATED_MEDIA_DATE, "mediaDate.lessThan=" + DEFAULT_MEDIA_DATE);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByMediaDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where mediaDate is greater than
        defaultMediaArchiveFiltering("mediaDate.greaterThan=" + SMALLER_MEDIA_DATE, "mediaDate.greaterThan=" + DEFAULT_MEDIA_DATE);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByReferenceTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where referenceType equals to
        defaultMediaArchiveFiltering("referenceType.equals=" + DEFAULT_REFERENCE_TYPE, "referenceType.equals=" + UPDATED_REFERENCE_TYPE);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByReferenceTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where referenceType in
        defaultMediaArchiveFiltering(
            "referenceType.in=" + DEFAULT_REFERENCE_TYPE + "," + UPDATED_REFERENCE_TYPE,
            "referenceType.in=" + UPDATED_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllMediaArchivesByReferenceTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where referenceType is not null
        defaultMediaArchiveFiltering("referenceType.specified=true", "referenceType.specified=false");
    }

    @Test
    @Transactional
    void getAllMediaArchivesByReferenceTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where referenceType contains
        defaultMediaArchiveFiltering(
            "referenceType.contains=" + DEFAULT_REFERENCE_TYPE,
            "referenceType.contains=" + UPDATED_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllMediaArchivesByReferenceTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where referenceType does not contain
        defaultMediaArchiveFiltering(
            "referenceType.doesNotContain=" + UPDATED_REFERENCE_TYPE,
            "referenceType.doesNotContain=" + DEFAULT_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllMediaArchivesByReferenceNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where referenceNo equals to
        defaultMediaArchiveFiltering("referenceNo.equals=" + DEFAULT_REFERENCE_NO, "referenceNo.equals=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByReferenceNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where referenceNo in
        defaultMediaArchiveFiltering(
            "referenceNo.in=" + DEFAULT_REFERENCE_NO + "," + UPDATED_REFERENCE_NO,
            "referenceNo.in=" + UPDATED_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllMediaArchivesByReferenceNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where referenceNo is not null
        defaultMediaArchiveFiltering("referenceNo.specified=true", "referenceNo.specified=false");
    }

    @Test
    @Transactional
    void getAllMediaArchivesByReferenceNoContainsSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where referenceNo contains
        defaultMediaArchiveFiltering("referenceNo.contains=" + DEFAULT_REFERENCE_NO, "referenceNo.contains=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByReferenceNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where referenceNo does not contain
        defaultMediaArchiveFiltering(
            "referenceNo.doesNotContain=" + UPDATED_REFERENCE_NO,
            "referenceNo.doesNotContain=" + DEFAULT_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllMediaArchivesByFileUrlIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where fileUrl equals to
        defaultMediaArchiveFiltering("fileUrl.equals=" + DEFAULT_FILE_URL, "fileUrl.equals=" + UPDATED_FILE_URL);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByFileUrlIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where fileUrl in
        defaultMediaArchiveFiltering("fileUrl.in=" + DEFAULT_FILE_URL + "," + UPDATED_FILE_URL, "fileUrl.in=" + UPDATED_FILE_URL);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByFileUrlIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where fileUrl is not null
        defaultMediaArchiveFiltering("fileUrl.specified=true", "fileUrl.specified=false");
    }

    @Test
    @Transactional
    void getAllMediaArchivesByFileUrlContainsSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where fileUrl contains
        defaultMediaArchiveFiltering("fileUrl.contains=" + DEFAULT_FILE_URL, "fileUrl.contains=" + UPDATED_FILE_URL);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByFileUrlNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where fileUrl does not contain
        defaultMediaArchiveFiltering("fileUrl.doesNotContain=" + UPDATED_FILE_URL, "fileUrl.doesNotContain=" + DEFAULT_FILE_URL);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByThumbnailUrlIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where thumbnailUrl equals to
        defaultMediaArchiveFiltering("thumbnailUrl.equals=" + DEFAULT_THUMBNAIL_URL, "thumbnailUrl.equals=" + UPDATED_THUMBNAIL_URL);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByThumbnailUrlIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where thumbnailUrl in
        defaultMediaArchiveFiltering(
            "thumbnailUrl.in=" + DEFAULT_THUMBNAIL_URL + "," + UPDATED_THUMBNAIL_URL,
            "thumbnailUrl.in=" + UPDATED_THUMBNAIL_URL
        );
    }

    @Test
    @Transactional
    void getAllMediaArchivesByThumbnailUrlIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where thumbnailUrl is not null
        defaultMediaArchiveFiltering("thumbnailUrl.specified=true", "thumbnailUrl.specified=false");
    }

    @Test
    @Transactional
    void getAllMediaArchivesByThumbnailUrlContainsSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where thumbnailUrl contains
        defaultMediaArchiveFiltering("thumbnailUrl.contains=" + DEFAULT_THUMBNAIL_URL, "thumbnailUrl.contains=" + UPDATED_THUMBNAIL_URL);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByThumbnailUrlNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where thumbnailUrl does not contain
        defaultMediaArchiveFiltering(
            "thumbnailUrl.doesNotContain=" + UPDATED_THUMBNAIL_URL,
            "thumbnailUrl.doesNotContain=" + DEFAULT_THUMBNAIL_URL
        );
    }

    @Test
    @Transactional
    void getAllMediaArchivesBySpeakerOrJathaNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where speakerOrJathaName equals to
        defaultMediaArchiveFiltering(
            "speakerOrJathaName.equals=" + DEFAULT_SPEAKER_OR_JATHA_NAME,
            "speakerOrJathaName.equals=" + UPDATED_SPEAKER_OR_JATHA_NAME
        );
    }

    @Test
    @Transactional
    void getAllMediaArchivesBySpeakerOrJathaNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where speakerOrJathaName in
        defaultMediaArchiveFiltering(
            "speakerOrJathaName.in=" + DEFAULT_SPEAKER_OR_JATHA_NAME + "," + UPDATED_SPEAKER_OR_JATHA_NAME,
            "speakerOrJathaName.in=" + UPDATED_SPEAKER_OR_JATHA_NAME
        );
    }

    @Test
    @Transactional
    void getAllMediaArchivesBySpeakerOrJathaNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where speakerOrJathaName is not null
        defaultMediaArchiveFiltering("speakerOrJathaName.specified=true", "speakerOrJathaName.specified=false");
    }

    @Test
    @Transactional
    void getAllMediaArchivesBySpeakerOrJathaNameContainsSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where speakerOrJathaName contains
        defaultMediaArchiveFiltering(
            "speakerOrJathaName.contains=" + DEFAULT_SPEAKER_OR_JATHA_NAME,
            "speakerOrJathaName.contains=" + UPDATED_SPEAKER_OR_JATHA_NAME
        );
    }

    @Test
    @Transactional
    void getAllMediaArchivesBySpeakerOrJathaNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where speakerOrJathaName does not contain
        defaultMediaArchiveFiltering(
            "speakerOrJathaName.doesNotContain=" + UPDATED_SPEAKER_OR_JATHA_NAME,
            "speakerOrJathaName.doesNotContain=" + DEFAULT_SPEAKER_OR_JATHA_NAME
        );
    }

    @Test
    @Transactional
    void getAllMediaArchivesByTagsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where tags equals to
        defaultMediaArchiveFiltering("tags.equals=" + DEFAULT_TAGS, "tags.equals=" + UPDATED_TAGS);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByTagsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where tags in
        defaultMediaArchiveFiltering("tags.in=" + DEFAULT_TAGS + "," + UPDATED_TAGS, "tags.in=" + UPDATED_TAGS);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByTagsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where tags is not null
        defaultMediaArchiveFiltering("tags.specified=true", "tags.specified=false");
    }

    @Test
    @Transactional
    void getAllMediaArchivesByTagsContainsSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where tags contains
        defaultMediaArchiveFiltering("tags.contains=" + DEFAULT_TAGS, "tags.contains=" + UPDATED_TAGS);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByTagsNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where tags does not contain
        defaultMediaArchiveFiltering("tags.doesNotContain=" + UPDATED_TAGS, "tags.doesNotContain=" + DEFAULT_TAGS);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByPublishedIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where published equals to
        defaultMediaArchiveFiltering("published.equals=" + DEFAULT_PUBLISHED, "published.equals=" + UPDATED_PUBLISHED);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByPublishedIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where published in
        defaultMediaArchiveFiltering("published.in=" + DEFAULT_PUBLISHED + "," + UPDATED_PUBLISHED, "published.in=" + UPDATED_PUBLISHED);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByPublishedIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where published is not null
        defaultMediaArchiveFiltering("published.specified=true", "published.specified=false");
    }

    @Test
    @Transactional
    void getAllMediaArchivesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where createdDate equals to
        defaultMediaArchiveFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where createdDate in
        defaultMediaArchiveFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllMediaArchivesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where createdDate is not null
        defaultMediaArchiveFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllMediaArchivesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where createdBy equals to
        defaultMediaArchiveFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where createdBy in
        defaultMediaArchiveFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where createdBy is not null
        defaultMediaArchiveFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllMediaArchivesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where createdBy contains
        defaultMediaArchiveFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMediaArchivesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        // Get all the mediaArchiveList where createdBy does not contain
        defaultMediaArchiveFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    private void defaultMediaArchiveFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMediaArchiveShouldBeFound(shouldBeFound);
        defaultMediaArchiveShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMediaArchiveShouldBeFound(String filter) throws Exception {
        restMediaArchiveMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(mediaArchive.getId().intValue())))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].uploadableMediaType").value(hasItem(DEFAULT_UPLOADABLE_MEDIA_TYPE.toString())))
            .andExpect(jsonPath("$.[*].mediaDate").value(hasItem(DEFAULT_MEDIA_DATE.toString())))
            .andExpect(jsonPath("$.[*].referenceType").value(hasItem(DEFAULT_REFERENCE_TYPE)))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].fileUrl").value(hasItem(DEFAULT_FILE_URL)))
            .andExpect(jsonPath("$.[*].thumbnailUrl").value(hasItem(DEFAULT_THUMBNAIL_URL)))
            .andExpect(jsonPath("$.[*].speakerOrJathaName").value(hasItem(DEFAULT_SPEAKER_OR_JATHA_NAME)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].tags").value(hasItem(DEFAULT_TAGS)))
            .andExpect(jsonPath("$.[*].published").value(hasItem(DEFAULT_PUBLISHED)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));

        // Check, that the count call also returns 1
        restMediaArchiveMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMediaArchiveShouldNotBeFound(String filter) throws Exception {
        restMediaArchiveMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMediaArchiveMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMediaArchive() throws Exception {
        // Get the mediaArchive
        restMediaArchiveMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMediaArchive() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mediaArchive
        MediaArchive updatedMediaArchive = mediaArchiveRepository.findById(mediaArchive.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMediaArchive are not directly saved in db
        em.detach(updatedMediaArchive);
        updatedMediaArchive
            .title(UPDATED_TITLE)
            .uploadableMediaType(UPDATED_UPLOADABLE_MEDIA_TYPE)
            .mediaDate(UPDATED_MEDIA_DATE)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .fileUrl(UPDATED_FILE_URL)
            .thumbnailUrl(UPDATED_THUMBNAIL_URL)
            .speakerOrJathaName(UPDATED_SPEAKER_OR_JATHA_NAME)
            .description(UPDATED_DESCRIPTION)
            .tags(UPDATED_TAGS)
            .published(UPDATED_PUBLISHED)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
        MediaArchiveDTO mediaArchiveDTO = mediaArchiveMapper.toDto(updatedMediaArchive);

        restMediaArchiveMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mediaArchiveDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mediaArchiveDTO))
            )
            .andExpect(status().isOk());

        // Validate the MediaArchive in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMediaArchiveToMatchAllProperties(updatedMediaArchive);
    }

    @Test
    @Transactional
    void putNonExistingMediaArchive() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mediaArchive.setId(longCount.incrementAndGet());

        // Create the MediaArchive
        MediaArchiveDTO mediaArchiveDTO = mediaArchiveMapper.toDto(mediaArchive);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMediaArchiveMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mediaArchiveDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mediaArchiveDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MediaArchive in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMediaArchive() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mediaArchive.setId(longCount.incrementAndGet());

        // Create the MediaArchive
        MediaArchiveDTO mediaArchiveDTO = mediaArchiveMapper.toDto(mediaArchive);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMediaArchiveMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mediaArchiveDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MediaArchive in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMediaArchive() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mediaArchive.setId(longCount.incrementAndGet());

        // Create the MediaArchive
        MediaArchiveDTO mediaArchiveDTO = mediaArchiveMapper.toDto(mediaArchive);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMediaArchiveMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mediaArchiveDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MediaArchive in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMediaArchiveWithPatch() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mediaArchive using partial update
        MediaArchive partialUpdatedMediaArchive = new MediaArchive();
        partialUpdatedMediaArchive.setId(mediaArchive.getId());

        partialUpdatedMediaArchive
            .title(UPDATED_TITLE)
            .uploadableMediaType(UPDATED_UPLOADABLE_MEDIA_TYPE)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .fileUrl(UPDATED_FILE_URL)
            .speakerOrJathaName(UPDATED_SPEAKER_OR_JATHA_NAME)
            .tags(UPDATED_TAGS)
            .published(UPDATED_PUBLISHED);

        restMediaArchiveMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMediaArchive.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMediaArchive))
            )
            .andExpect(status().isOk());

        // Validate the MediaArchive in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMediaArchiveUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMediaArchive, mediaArchive),
            getPersistedMediaArchive(mediaArchive)
        );
    }

    @Test
    @Transactional
    void fullUpdateMediaArchiveWithPatch() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mediaArchive using partial update
        MediaArchive partialUpdatedMediaArchive = new MediaArchive();
        partialUpdatedMediaArchive.setId(mediaArchive.getId());

        partialUpdatedMediaArchive
            .title(UPDATED_TITLE)
            .uploadableMediaType(UPDATED_UPLOADABLE_MEDIA_TYPE)
            .mediaDate(UPDATED_MEDIA_DATE)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .fileUrl(UPDATED_FILE_URL)
            .thumbnailUrl(UPDATED_THUMBNAIL_URL)
            .speakerOrJathaName(UPDATED_SPEAKER_OR_JATHA_NAME)
            .description(UPDATED_DESCRIPTION)
            .tags(UPDATED_TAGS)
            .published(UPDATED_PUBLISHED)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);

        restMediaArchiveMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMediaArchive.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMediaArchive))
            )
            .andExpect(status().isOk());

        // Validate the MediaArchive in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMediaArchiveUpdatableFieldsEquals(partialUpdatedMediaArchive, getPersistedMediaArchive(partialUpdatedMediaArchive));
    }

    @Test
    @Transactional
    void patchNonExistingMediaArchive() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mediaArchive.setId(longCount.incrementAndGet());

        // Create the MediaArchive
        MediaArchiveDTO mediaArchiveDTO = mediaArchiveMapper.toDto(mediaArchive);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMediaArchiveMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, mediaArchiveDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mediaArchiveDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MediaArchive in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMediaArchive() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mediaArchive.setId(longCount.incrementAndGet());

        // Create the MediaArchive
        MediaArchiveDTO mediaArchiveDTO = mediaArchiveMapper.toDto(mediaArchive);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMediaArchiveMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mediaArchiveDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MediaArchive in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMediaArchive() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mediaArchive.setId(longCount.incrementAndGet());

        // Create the MediaArchive
        MediaArchiveDTO mediaArchiveDTO = mediaArchiveMapper.toDto(mediaArchive);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMediaArchiveMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(mediaArchiveDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MediaArchive in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMediaArchive() throws Exception {
        // Initialize the database
        insertedMediaArchive = mediaArchiveRepository.saveAndFlush(mediaArchive);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the mediaArchive
        restMediaArchiveMockMvc
            .perform(delete(ENTITY_API_URL_ID, mediaArchive.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return mediaArchiveRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected MediaArchive getPersistedMediaArchive(MediaArchive mediaArchive) {
        return mediaArchiveRepository.findById(mediaArchive.getId()).orElseThrow();
    }

    protected void assertPersistedMediaArchiveToMatchAllProperties(MediaArchive expectedMediaArchive) {
        assertMediaArchiveAllPropertiesEquals(expectedMediaArchive, getPersistedMediaArchive(expectedMediaArchive));
    }

    protected void assertPersistedMediaArchiveToMatchUpdatableProperties(MediaArchive expectedMediaArchive) {
        assertMediaArchiveAllUpdatablePropertiesEquals(expectedMediaArchive, getPersistedMediaArchive(expectedMediaArchive));
    }
}
