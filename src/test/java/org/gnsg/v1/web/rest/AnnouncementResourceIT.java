package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.AnnouncementAsserts.*;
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
import org.gnsg.v1.domain.Announcement;
import org.gnsg.v1.domain.enumeration.AnnouncementStatus;
import org.gnsg.v1.repository.AnnouncementRepository;
import org.gnsg.v1.service.dto.AnnouncementDTO;
import org.gnsg.v1.service.mapper.AnnouncementMapper;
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
 * Integration tests for the {@link AnnouncementResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AnnouncementResourceIT {

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final String DEFAULT_LANGUAGE = "AAAAAAAAAA";
    private static final String UPDATED_LANGUAGE = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_ANNOUNCEMENT_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_ANNOUNCEMENT_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_ANNOUNCEMENT_DATE = LocalDate.ofEpochDay(-1L);

    private static final Instant DEFAULT_PUBLISH_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_PUBLISH_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_EXPIRE_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_EXPIRE_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CHANNEL = "AAAAAAAAAA";
    private static final String UPDATED_CHANNEL = "BBBBBBBBBB";

    private static final AnnouncementStatus DEFAULT_STATUS = AnnouncementStatus.DRAFT;
    private static final AnnouncementStatus UPDATED_STATUS = AnnouncementStatus.SCHEDULED;

    private static final String DEFAULT_MESSAGE = "AAAAAAAAAA";
    private static final String UPDATED_MESSAGE = "BBBBBBBBBB";

    private static final String DEFAULT_REFERENCE_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_REFERENCE_NO = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_NO = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/announcements";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AnnouncementRepository announcementRepository;

    @Autowired
    private AnnouncementMapper announcementMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAnnouncementMockMvc;

    private Announcement announcement;

    private Announcement insertedAnnouncement;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Announcement createEntity() {
        return new Announcement()
            .title(DEFAULT_TITLE)
            .language(DEFAULT_LANGUAGE)
            .announcementDate(DEFAULT_ANNOUNCEMENT_DATE)
            .publishAt(DEFAULT_PUBLISH_AT)
            .expireAt(DEFAULT_EXPIRE_AT)
            .channel(DEFAULT_CHANNEL)
            .status(DEFAULT_STATUS)
            .message(DEFAULT_MESSAGE)
            .referenceType(DEFAULT_REFERENCE_TYPE)
            .referenceNo(DEFAULT_REFERENCE_NO)
            .createdDate(DEFAULT_CREATED_DATE)
            .createdBy(DEFAULT_CREATED_BY);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Announcement createUpdatedEntity() {
        return new Announcement()
            .title(UPDATED_TITLE)
            .language(UPDATED_LANGUAGE)
            .announcementDate(UPDATED_ANNOUNCEMENT_DATE)
            .publishAt(UPDATED_PUBLISH_AT)
            .expireAt(UPDATED_EXPIRE_AT)
            .channel(UPDATED_CHANNEL)
            .status(UPDATED_STATUS)
            .message(UPDATED_MESSAGE)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
    }

    @BeforeEach
    void initTest() {
        announcement = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAnnouncement != null) {
            announcementRepository.delete(insertedAnnouncement);
            insertedAnnouncement = null;
        }
    }

    @Test
    @Transactional
    void createAnnouncement() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Announcement
        AnnouncementDTO announcementDTO = announcementMapper.toDto(announcement);
        var returnedAnnouncementDTO = om.readValue(
            restAnnouncementMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(announcementDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AnnouncementDTO.class
        );

        // Validate the Announcement in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAnnouncement = announcementMapper.toEntity(returnedAnnouncementDTO);
        assertAnnouncementUpdatableFieldsEquals(returnedAnnouncement, getPersistedAnnouncement(returnedAnnouncement));

        insertedAnnouncement = returnedAnnouncement;
    }

    @Test
    @Transactional
    void createAnnouncementWithExistingId() throws Exception {
        // Create the Announcement with an existing ID
        announcement.setId(1L);
        AnnouncementDTO announcementDTO = announcementMapper.toDto(announcement);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAnnouncementMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(announcementDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Announcement in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkTitleIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        announcement.setTitle(null);

        // Create the Announcement, which fails.
        AnnouncementDTO announcementDTO = announcementMapper.toDto(announcement);

        restAnnouncementMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(announcementDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        announcement.setStatus(null);

        // Create the Announcement, which fails.
        AnnouncementDTO announcementDTO = announcementMapper.toDto(announcement);

        restAnnouncementMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(announcementDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllAnnouncements() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList
        restAnnouncementMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(announcement.getId().intValue())))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].language").value(hasItem(DEFAULT_LANGUAGE)))
            .andExpect(jsonPath("$.[*].announcementDate").value(hasItem(DEFAULT_ANNOUNCEMENT_DATE.toString())))
            .andExpect(jsonPath("$.[*].publishAt").value(hasItem(DEFAULT_PUBLISH_AT.toString())))
            .andExpect(jsonPath("$.[*].expireAt").value(hasItem(DEFAULT_EXPIRE_AT.toString())))
            .andExpect(jsonPath("$.[*].channel").value(hasItem(DEFAULT_CHANNEL)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].message").value(hasItem(DEFAULT_MESSAGE)))
            .andExpect(jsonPath("$.[*].referenceType").value(hasItem(DEFAULT_REFERENCE_TYPE)))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));
    }

    @Test
    @Transactional
    void getAnnouncement() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get the announcement
        restAnnouncementMockMvc
            .perform(get(ENTITY_API_URL_ID, announcement.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(announcement.getId().intValue()))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE))
            .andExpect(jsonPath("$.language").value(DEFAULT_LANGUAGE))
            .andExpect(jsonPath("$.announcementDate").value(DEFAULT_ANNOUNCEMENT_DATE.toString()))
            .andExpect(jsonPath("$.publishAt").value(DEFAULT_PUBLISH_AT.toString()))
            .andExpect(jsonPath("$.expireAt").value(DEFAULT_EXPIRE_AT.toString()))
            .andExpect(jsonPath("$.channel").value(DEFAULT_CHANNEL))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.message").value(DEFAULT_MESSAGE))
            .andExpect(jsonPath("$.referenceType").value(DEFAULT_REFERENCE_TYPE))
            .andExpect(jsonPath("$.referenceNo").value(DEFAULT_REFERENCE_NO))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY));
    }

    @Test
    @Transactional
    void getAnnouncementsByIdFiltering() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        Long id = announcement.getId();

        defaultAnnouncementFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultAnnouncementFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultAnnouncementFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByTitleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where title equals to
        defaultAnnouncementFiltering("title.equals=" + DEFAULT_TITLE, "title.equals=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByTitleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where title in
        defaultAnnouncementFiltering("title.in=" + DEFAULT_TITLE + "," + UPDATED_TITLE, "title.in=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByTitleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where title is not null
        defaultAnnouncementFiltering("title.specified=true", "title.specified=false");
    }

    @Test
    @Transactional
    void getAllAnnouncementsByTitleContainsSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where title contains
        defaultAnnouncementFiltering("title.contains=" + DEFAULT_TITLE, "title.contains=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByTitleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where title does not contain
        defaultAnnouncementFiltering("title.doesNotContain=" + UPDATED_TITLE, "title.doesNotContain=" + DEFAULT_TITLE);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByLanguageIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where language equals to
        defaultAnnouncementFiltering("language.equals=" + DEFAULT_LANGUAGE, "language.equals=" + UPDATED_LANGUAGE);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByLanguageIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where language in
        defaultAnnouncementFiltering("language.in=" + DEFAULT_LANGUAGE + "," + UPDATED_LANGUAGE, "language.in=" + UPDATED_LANGUAGE);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByLanguageIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where language is not null
        defaultAnnouncementFiltering("language.specified=true", "language.specified=false");
    }

    @Test
    @Transactional
    void getAllAnnouncementsByLanguageContainsSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where language contains
        defaultAnnouncementFiltering("language.contains=" + DEFAULT_LANGUAGE, "language.contains=" + UPDATED_LANGUAGE);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByLanguageNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where language does not contain
        defaultAnnouncementFiltering("language.doesNotContain=" + UPDATED_LANGUAGE, "language.doesNotContain=" + DEFAULT_LANGUAGE);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByAnnouncementDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where announcementDate equals to
        defaultAnnouncementFiltering(
            "announcementDate.equals=" + DEFAULT_ANNOUNCEMENT_DATE,
            "announcementDate.equals=" + UPDATED_ANNOUNCEMENT_DATE
        );
    }

    @Test
    @Transactional
    void getAllAnnouncementsByAnnouncementDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where announcementDate in
        defaultAnnouncementFiltering(
            "announcementDate.in=" + DEFAULT_ANNOUNCEMENT_DATE + "," + UPDATED_ANNOUNCEMENT_DATE,
            "announcementDate.in=" + UPDATED_ANNOUNCEMENT_DATE
        );
    }

    @Test
    @Transactional
    void getAllAnnouncementsByAnnouncementDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where announcementDate is not null
        defaultAnnouncementFiltering("announcementDate.specified=true", "announcementDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAnnouncementsByAnnouncementDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where announcementDate is greater than or equal to
        defaultAnnouncementFiltering(
            "announcementDate.greaterThanOrEqual=" + DEFAULT_ANNOUNCEMENT_DATE,
            "announcementDate.greaterThanOrEqual=" + UPDATED_ANNOUNCEMENT_DATE
        );
    }

    @Test
    @Transactional
    void getAllAnnouncementsByAnnouncementDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where announcementDate is less than or equal to
        defaultAnnouncementFiltering(
            "announcementDate.lessThanOrEqual=" + DEFAULT_ANNOUNCEMENT_DATE,
            "announcementDate.lessThanOrEqual=" + SMALLER_ANNOUNCEMENT_DATE
        );
    }

    @Test
    @Transactional
    void getAllAnnouncementsByAnnouncementDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where announcementDate is less than
        defaultAnnouncementFiltering(
            "announcementDate.lessThan=" + UPDATED_ANNOUNCEMENT_DATE,
            "announcementDate.lessThan=" + DEFAULT_ANNOUNCEMENT_DATE
        );
    }

    @Test
    @Transactional
    void getAllAnnouncementsByAnnouncementDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where announcementDate is greater than
        defaultAnnouncementFiltering(
            "announcementDate.greaterThan=" + SMALLER_ANNOUNCEMENT_DATE,
            "announcementDate.greaterThan=" + DEFAULT_ANNOUNCEMENT_DATE
        );
    }

    @Test
    @Transactional
    void getAllAnnouncementsByPublishAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where publishAt equals to
        defaultAnnouncementFiltering("publishAt.equals=" + DEFAULT_PUBLISH_AT, "publishAt.equals=" + UPDATED_PUBLISH_AT);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByPublishAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where publishAt in
        defaultAnnouncementFiltering("publishAt.in=" + DEFAULT_PUBLISH_AT + "," + UPDATED_PUBLISH_AT, "publishAt.in=" + UPDATED_PUBLISH_AT);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByPublishAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where publishAt is not null
        defaultAnnouncementFiltering("publishAt.specified=true", "publishAt.specified=false");
    }

    @Test
    @Transactional
    void getAllAnnouncementsByExpireAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where expireAt equals to
        defaultAnnouncementFiltering("expireAt.equals=" + DEFAULT_EXPIRE_AT, "expireAt.equals=" + UPDATED_EXPIRE_AT);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByExpireAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where expireAt in
        defaultAnnouncementFiltering("expireAt.in=" + DEFAULT_EXPIRE_AT + "," + UPDATED_EXPIRE_AT, "expireAt.in=" + UPDATED_EXPIRE_AT);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByExpireAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where expireAt is not null
        defaultAnnouncementFiltering("expireAt.specified=true", "expireAt.specified=false");
    }

    @Test
    @Transactional
    void getAllAnnouncementsByChannelIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where channel equals to
        defaultAnnouncementFiltering("channel.equals=" + DEFAULT_CHANNEL, "channel.equals=" + UPDATED_CHANNEL);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByChannelIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where channel in
        defaultAnnouncementFiltering("channel.in=" + DEFAULT_CHANNEL + "," + UPDATED_CHANNEL, "channel.in=" + UPDATED_CHANNEL);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByChannelIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where channel is not null
        defaultAnnouncementFiltering("channel.specified=true", "channel.specified=false");
    }

    @Test
    @Transactional
    void getAllAnnouncementsByChannelContainsSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where channel contains
        defaultAnnouncementFiltering("channel.contains=" + DEFAULT_CHANNEL, "channel.contains=" + UPDATED_CHANNEL);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByChannelNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where channel does not contain
        defaultAnnouncementFiltering("channel.doesNotContain=" + UPDATED_CHANNEL, "channel.doesNotContain=" + DEFAULT_CHANNEL);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where status equals to
        defaultAnnouncementFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where status in
        defaultAnnouncementFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where status is not null
        defaultAnnouncementFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllAnnouncementsByReferenceTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where referenceType equals to
        defaultAnnouncementFiltering("referenceType.equals=" + DEFAULT_REFERENCE_TYPE, "referenceType.equals=" + UPDATED_REFERENCE_TYPE);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByReferenceTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where referenceType in
        defaultAnnouncementFiltering(
            "referenceType.in=" + DEFAULT_REFERENCE_TYPE + "," + UPDATED_REFERENCE_TYPE,
            "referenceType.in=" + UPDATED_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllAnnouncementsByReferenceTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where referenceType is not null
        defaultAnnouncementFiltering("referenceType.specified=true", "referenceType.specified=false");
    }

    @Test
    @Transactional
    void getAllAnnouncementsByReferenceTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where referenceType contains
        defaultAnnouncementFiltering(
            "referenceType.contains=" + DEFAULT_REFERENCE_TYPE,
            "referenceType.contains=" + UPDATED_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllAnnouncementsByReferenceTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where referenceType does not contain
        defaultAnnouncementFiltering(
            "referenceType.doesNotContain=" + UPDATED_REFERENCE_TYPE,
            "referenceType.doesNotContain=" + DEFAULT_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllAnnouncementsByReferenceNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where referenceNo equals to
        defaultAnnouncementFiltering("referenceNo.equals=" + DEFAULT_REFERENCE_NO, "referenceNo.equals=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByReferenceNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where referenceNo in
        defaultAnnouncementFiltering(
            "referenceNo.in=" + DEFAULT_REFERENCE_NO + "," + UPDATED_REFERENCE_NO,
            "referenceNo.in=" + UPDATED_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllAnnouncementsByReferenceNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where referenceNo is not null
        defaultAnnouncementFiltering("referenceNo.specified=true", "referenceNo.specified=false");
    }

    @Test
    @Transactional
    void getAllAnnouncementsByReferenceNoContainsSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where referenceNo contains
        defaultAnnouncementFiltering("referenceNo.contains=" + DEFAULT_REFERENCE_NO, "referenceNo.contains=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByReferenceNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where referenceNo does not contain
        defaultAnnouncementFiltering(
            "referenceNo.doesNotContain=" + UPDATED_REFERENCE_NO,
            "referenceNo.doesNotContain=" + DEFAULT_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllAnnouncementsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where createdDate equals to
        defaultAnnouncementFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where createdDate in
        defaultAnnouncementFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAnnouncementsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where createdDate is not null
        defaultAnnouncementFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAnnouncementsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where createdBy equals to
        defaultAnnouncementFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where createdBy in
        defaultAnnouncementFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where createdBy is not null
        defaultAnnouncementFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAnnouncementsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where createdBy contains
        defaultAnnouncementFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAnnouncementsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        // Get all the announcementList where createdBy does not contain
        defaultAnnouncementFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    private void defaultAnnouncementFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultAnnouncementShouldBeFound(shouldBeFound);
        defaultAnnouncementShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultAnnouncementShouldBeFound(String filter) throws Exception {
        restAnnouncementMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(announcement.getId().intValue())))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].language").value(hasItem(DEFAULT_LANGUAGE)))
            .andExpect(jsonPath("$.[*].announcementDate").value(hasItem(DEFAULT_ANNOUNCEMENT_DATE.toString())))
            .andExpect(jsonPath("$.[*].publishAt").value(hasItem(DEFAULT_PUBLISH_AT.toString())))
            .andExpect(jsonPath("$.[*].expireAt").value(hasItem(DEFAULT_EXPIRE_AT.toString())))
            .andExpect(jsonPath("$.[*].channel").value(hasItem(DEFAULT_CHANNEL)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].message").value(hasItem(DEFAULT_MESSAGE)))
            .andExpect(jsonPath("$.[*].referenceType").value(hasItem(DEFAULT_REFERENCE_TYPE)))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));

        // Check, that the count call also returns 1
        restAnnouncementMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultAnnouncementShouldNotBeFound(String filter) throws Exception {
        restAnnouncementMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restAnnouncementMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingAnnouncement() throws Exception {
        // Get the announcement
        restAnnouncementMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAnnouncement() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the announcement
        Announcement updatedAnnouncement = announcementRepository.findById(announcement.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAnnouncement are not directly saved in db
        em.detach(updatedAnnouncement);
        updatedAnnouncement
            .title(UPDATED_TITLE)
            .language(UPDATED_LANGUAGE)
            .announcementDate(UPDATED_ANNOUNCEMENT_DATE)
            .publishAt(UPDATED_PUBLISH_AT)
            .expireAt(UPDATED_EXPIRE_AT)
            .channel(UPDATED_CHANNEL)
            .status(UPDATED_STATUS)
            .message(UPDATED_MESSAGE)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
        AnnouncementDTO announcementDTO = announcementMapper.toDto(updatedAnnouncement);

        restAnnouncementMockMvc
            .perform(
                put(ENTITY_API_URL_ID, announcementDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(announcementDTO))
            )
            .andExpect(status().isOk());

        // Validate the Announcement in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAnnouncementToMatchAllProperties(updatedAnnouncement);
    }

    @Test
    @Transactional
    void putNonExistingAnnouncement() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        announcement.setId(longCount.incrementAndGet());

        // Create the Announcement
        AnnouncementDTO announcementDTO = announcementMapper.toDto(announcement);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAnnouncementMockMvc
            .perform(
                put(ENTITY_API_URL_ID, announcementDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(announcementDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Announcement in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAnnouncement() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        announcement.setId(longCount.incrementAndGet());

        // Create the Announcement
        AnnouncementDTO announcementDTO = announcementMapper.toDto(announcement);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAnnouncementMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(announcementDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Announcement in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAnnouncement() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        announcement.setId(longCount.incrementAndGet());

        // Create the Announcement
        AnnouncementDTO announcementDTO = announcementMapper.toDto(announcement);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAnnouncementMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(announcementDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Announcement in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAnnouncementWithPatch() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the announcement using partial update
        Announcement partialUpdatedAnnouncement = new Announcement();
        partialUpdatedAnnouncement.setId(announcement.getId());

        partialUpdatedAnnouncement
            .announcementDate(UPDATED_ANNOUNCEMENT_DATE)
            .publishAt(UPDATED_PUBLISH_AT)
            .expireAt(UPDATED_EXPIRE_AT)
            .message(UPDATED_MESSAGE)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);

        restAnnouncementMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAnnouncement.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAnnouncement))
            )
            .andExpect(status().isOk());

        // Validate the Announcement in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAnnouncementUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAnnouncement, announcement),
            getPersistedAnnouncement(announcement)
        );
    }

    @Test
    @Transactional
    void fullUpdateAnnouncementWithPatch() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the announcement using partial update
        Announcement partialUpdatedAnnouncement = new Announcement();
        partialUpdatedAnnouncement.setId(announcement.getId());

        partialUpdatedAnnouncement
            .title(UPDATED_TITLE)
            .language(UPDATED_LANGUAGE)
            .announcementDate(UPDATED_ANNOUNCEMENT_DATE)
            .publishAt(UPDATED_PUBLISH_AT)
            .expireAt(UPDATED_EXPIRE_AT)
            .channel(UPDATED_CHANNEL)
            .status(UPDATED_STATUS)
            .message(UPDATED_MESSAGE)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);

        restAnnouncementMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAnnouncement.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAnnouncement))
            )
            .andExpect(status().isOk());

        // Validate the Announcement in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAnnouncementUpdatableFieldsEquals(partialUpdatedAnnouncement, getPersistedAnnouncement(partialUpdatedAnnouncement));
    }

    @Test
    @Transactional
    void patchNonExistingAnnouncement() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        announcement.setId(longCount.incrementAndGet());

        // Create the Announcement
        AnnouncementDTO announcementDTO = announcementMapper.toDto(announcement);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAnnouncementMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, announcementDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(announcementDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Announcement in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAnnouncement() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        announcement.setId(longCount.incrementAndGet());

        // Create the Announcement
        AnnouncementDTO announcementDTO = announcementMapper.toDto(announcement);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAnnouncementMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(announcementDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Announcement in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAnnouncement() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        announcement.setId(longCount.incrementAndGet());

        // Create the Announcement
        AnnouncementDTO announcementDTO = announcementMapper.toDto(announcement);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAnnouncementMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(announcementDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Announcement in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAnnouncement() throws Exception {
        // Initialize the database
        insertedAnnouncement = announcementRepository.saveAndFlush(announcement);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the announcement
        restAnnouncementMockMvc
            .perform(delete(ENTITY_API_URL_ID, announcement.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return announcementRepository.count();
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

    protected Announcement getPersistedAnnouncement(Announcement announcement) {
        return announcementRepository.findById(announcement.getId()).orElseThrow();
    }

    protected void assertPersistedAnnouncementToMatchAllProperties(Announcement expectedAnnouncement) {
        assertAnnouncementAllPropertiesEquals(expectedAnnouncement, getPersistedAnnouncement(expectedAnnouncement));
    }

    protected void assertPersistedAnnouncementToMatchUpdatableProperties(Announcement expectedAnnouncement) {
        assertAnnouncementAllUpdatablePropertiesEquals(expectedAnnouncement, getPersistedAnnouncement(expectedAnnouncement));
    }
}
