package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.AuditEventAsserts.*;
import static org.gnsg.v1.web.rest.TestUtil.createUpdateProxyForBean;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.gnsg.v1.IntegrationTest;
import org.gnsg.v1.domain.AuditEvent;
import org.gnsg.v1.repository.AuditEventRepository;
import org.gnsg.v1.service.dto.AuditEventDTO;
import org.gnsg.v1.service.mapper.AuditEventMapper;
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
 * Integration tests for the {@link AuditEventResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AuditEventResourceIT {

    private static final String DEFAULT_ENTITY_NAME = "AAAAAAAAAA";
    private static final String UPDATED_ENTITY_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_ENTITY_ID = "AAAAAAAAAA";
    private static final String UPDATED_ENTITY_ID = "BBBBBBBBBB";

    private static final String DEFAULT_ACTION = "AAAAAAAAAA";
    private static final String UPDATED_ACTION = "BBBBBBBBBB";

    private static final String DEFAULT_OLD_VALUE = "AAAAAAAAAA";
    private static final String UPDATED_OLD_VALUE = "BBBBBBBBBB";

    private static final String DEFAULT_NEW_VALUE = "AAAAAAAAAA";
    private static final String UPDATED_NEW_VALUE = "BBBBBBBBBB";

    private static final String DEFAULT_CHANGED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CHANGED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CHANGED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CHANGED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_IP_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_IP_ADDRESS = "BBBBBBBBBB";

    private static final String DEFAULT_USER_AGENT = "AAAAAAAAAA";
    private static final String UPDATED_USER_AGENT = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/audit-events";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AuditEventRepository auditEventRepository;

    @Autowired
    private AuditEventMapper auditEventMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAuditEventMockMvc;

    private AuditEvent auditEvent;

    private AuditEvent insertedAuditEvent;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AuditEvent createEntity() {
        return new AuditEvent()
            .entityName(DEFAULT_ENTITY_NAME)
            .entityId(DEFAULT_ENTITY_ID)
            .action(DEFAULT_ACTION)
            .oldValue(DEFAULT_OLD_VALUE)
            .newValue(DEFAULT_NEW_VALUE)
            .changedBy(DEFAULT_CHANGED_BY)
            .changedAt(DEFAULT_CHANGED_AT)
            .ipAddress(DEFAULT_IP_ADDRESS)
            .userAgent(DEFAULT_USER_AGENT);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AuditEvent createUpdatedEntity() {
        return new AuditEvent()
            .entityName(UPDATED_ENTITY_NAME)
            .entityId(UPDATED_ENTITY_ID)
            .action(UPDATED_ACTION)
            .oldValue(UPDATED_OLD_VALUE)
            .newValue(UPDATED_NEW_VALUE)
            .changedBy(UPDATED_CHANGED_BY)
            .changedAt(UPDATED_CHANGED_AT)
            .ipAddress(UPDATED_IP_ADDRESS)
            .userAgent(UPDATED_USER_AGENT);
    }

    @BeforeEach
    void initTest() {
        auditEvent = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAuditEvent != null) {
            auditEventRepository.delete(insertedAuditEvent);
            insertedAuditEvent = null;
        }
    }

    @Test
    @Transactional
    void createAuditEvent() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AuditEvent
        AuditEventDTO auditEventDTO = auditEventMapper.toDto(auditEvent);
        var returnedAuditEventDTO = om.readValue(
            restAuditEventMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(auditEventDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AuditEventDTO.class
        );

        // Validate the AuditEvent in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAuditEvent = auditEventMapper.toEntity(returnedAuditEventDTO);
        assertAuditEventUpdatableFieldsEquals(returnedAuditEvent, getPersistedAuditEvent(returnedAuditEvent));

        insertedAuditEvent = returnedAuditEvent;
    }

    @Test
    @Transactional
    void createAuditEventWithExistingId() throws Exception {
        // Create the AuditEvent with an existing ID
        auditEvent.setId(1L);
        AuditEventDTO auditEventDTO = auditEventMapper.toDto(auditEvent);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAuditEventMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(auditEventDTO)))
            .andExpect(status().isBadRequest());

        // Validate the AuditEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkEntityNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        auditEvent.setEntityName(null);

        // Create the AuditEvent, which fails.
        AuditEventDTO auditEventDTO = auditEventMapper.toDto(auditEvent);

        restAuditEventMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(auditEventDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        auditEvent.setAction(null);

        // Create the AuditEvent, which fails.
        AuditEventDTO auditEventDTO = auditEventMapper.toDto(auditEvent);

        restAuditEventMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(auditEventDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllAuditEvents() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList
        restAuditEventMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(auditEvent.getId().intValue())))
            .andExpect(jsonPath("$.[*].entityName").value(hasItem(DEFAULT_ENTITY_NAME)))
            .andExpect(jsonPath("$.[*].entityId").value(hasItem(DEFAULT_ENTITY_ID)))
            .andExpect(jsonPath("$.[*].action").value(hasItem(DEFAULT_ACTION)))
            .andExpect(jsonPath("$.[*].oldValue").value(hasItem(DEFAULT_OLD_VALUE)))
            .andExpect(jsonPath("$.[*].newValue").value(hasItem(DEFAULT_NEW_VALUE)))
            .andExpect(jsonPath("$.[*].changedBy").value(hasItem(DEFAULT_CHANGED_BY)))
            .andExpect(jsonPath("$.[*].changedAt").value(hasItem(DEFAULT_CHANGED_AT.toString())))
            .andExpect(jsonPath("$.[*].ipAddress").value(hasItem(DEFAULT_IP_ADDRESS)))
            .andExpect(jsonPath("$.[*].userAgent").value(hasItem(DEFAULT_USER_AGENT)));
    }

    @Test
    @Transactional
    void getAuditEvent() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get the auditEvent
        restAuditEventMockMvc
            .perform(get(ENTITY_API_URL_ID, auditEvent.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(auditEvent.getId().intValue()))
            .andExpect(jsonPath("$.entityName").value(DEFAULT_ENTITY_NAME))
            .andExpect(jsonPath("$.entityId").value(DEFAULT_ENTITY_ID))
            .andExpect(jsonPath("$.action").value(DEFAULT_ACTION))
            .andExpect(jsonPath("$.oldValue").value(DEFAULT_OLD_VALUE))
            .andExpect(jsonPath("$.newValue").value(DEFAULT_NEW_VALUE))
            .andExpect(jsonPath("$.changedBy").value(DEFAULT_CHANGED_BY))
            .andExpect(jsonPath("$.changedAt").value(DEFAULT_CHANGED_AT.toString()))
            .andExpect(jsonPath("$.ipAddress").value(DEFAULT_IP_ADDRESS))
            .andExpect(jsonPath("$.userAgent").value(DEFAULT_USER_AGENT));
    }

    @Test
    @Transactional
    void getAuditEventsByIdFiltering() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        Long id = auditEvent.getId();

        defaultAuditEventFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultAuditEventFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultAuditEventFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllAuditEventsByEntityNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where entityName equals to
        defaultAuditEventFiltering("entityName.equals=" + DEFAULT_ENTITY_NAME, "entityName.equals=" + UPDATED_ENTITY_NAME);
    }

    @Test
    @Transactional
    void getAllAuditEventsByEntityNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where entityName in
        defaultAuditEventFiltering(
            "entityName.in=" + DEFAULT_ENTITY_NAME + "," + UPDATED_ENTITY_NAME,
            "entityName.in=" + UPDATED_ENTITY_NAME
        );
    }

    @Test
    @Transactional
    void getAllAuditEventsByEntityNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where entityName is not null
        defaultAuditEventFiltering("entityName.specified=true", "entityName.specified=false");
    }

    @Test
    @Transactional
    void getAllAuditEventsByEntityNameContainsSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where entityName contains
        defaultAuditEventFiltering("entityName.contains=" + DEFAULT_ENTITY_NAME, "entityName.contains=" + UPDATED_ENTITY_NAME);
    }

    @Test
    @Transactional
    void getAllAuditEventsByEntityNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where entityName does not contain
        defaultAuditEventFiltering("entityName.doesNotContain=" + UPDATED_ENTITY_NAME, "entityName.doesNotContain=" + DEFAULT_ENTITY_NAME);
    }

    @Test
    @Transactional
    void getAllAuditEventsByEntityIdIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where entityId equals to
        defaultAuditEventFiltering("entityId.equals=" + DEFAULT_ENTITY_ID, "entityId.equals=" + UPDATED_ENTITY_ID);
    }

    @Test
    @Transactional
    void getAllAuditEventsByEntityIdIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where entityId in
        defaultAuditEventFiltering("entityId.in=" + DEFAULT_ENTITY_ID + "," + UPDATED_ENTITY_ID, "entityId.in=" + UPDATED_ENTITY_ID);
    }

    @Test
    @Transactional
    void getAllAuditEventsByEntityIdIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where entityId is not null
        defaultAuditEventFiltering("entityId.specified=true", "entityId.specified=false");
    }

    @Test
    @Transactional
    void getAllAuditEventsByEntityIdContainsSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where entityId contains
        defaultAuditEventFiltering("entityId.contains=" + DEFAULT_ENTITY_ID, "entityId.contains=" + UPDATED_ENTITY_ID);
    }

    @Test
    @Transactional
    void getAllAuditEventsByEntityIdNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where entityId does not contain
        defaultAuditEventFiltering("entityId.doesNotContain=" + UPDATED_ENTITY_ID, "entityId.doesNotContain=" + DEFAULT_ENTITY_ID);
    }

    @Test
    @Transactional
    void getAllAuditEventsByActionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where action equals to
        defaultAuditEventFiltering("action.equals=" + DEFAULT_ACTION, "action.equals=" + UPDATED_ACTION);
    }

    @Test
    @Transactional
    void getAllAuditEventsByActionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where action in
        defaultAuditEventFiltering("action.in=" + DEFAULT_ACTION + "," + UPDATED_ACTION, "action.in=" + UPDATED_ACTION);
    }

    @Test
    @Transactional
    void getAllAuditEventsByActionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where action is not null
        defaultAuditEventFiltering("action.specified=true", "action.specified=false");
    }

    @Test
    @Transactional
    void getAllAuditEventsByActionContainsSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where action contains
        defaultAuditEventFiltering("action.contains=" + DEFAULT_ACTION, "action.contains=" + UPDATED_ACTION);
    }

    @Test
    @Transactional
    void getAllAuditEventsByActionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where action does not contain
        defaultAuditEventFiltering("action.doesNotContain=" + UPDATED_ACTION, "action.doesNotContain=" + DEFAULT_ACTION);
    }

    @Test
    @Transactional
    void getAllAuditEventsByChangedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where changedBy equals to
        defaultAuditEventFiltering("changedBy.equals=" + DEFAULT_CHANGED_BY, "changedBy.equals=" + UPDATED_CHANGED_BY);
    }

    @Test
    @Transactional
    void getAllAuditEventsByChangedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where changedBy in
        defaultAuditEventFiltering("changedBy.in=" + DEFAULT_CHANGED_BY + "," + UPDATED_CHANGED_BY, "changedBy.in=" + UPDATED_CHANGED_BY);
    }

    @Test
    @Transactional
    void getAllAuditEventsByChangedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where changedBy is not null
        defaultAuditEventFiltering("changedBy.specified=true", "changedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAuditEventsByChangedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where changedBy contains
        defaultAuditEventFiltering("changedBy.contains=" + DEFAULT_CHANGED_BY, "changedBy.contains=" + UPDATED_CHANGED_BY);
    }

    @Test
    @Transactional
    void getAllAuditEventsByChangedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where changedBy does not contain
        defaultAuditEventFiltering("changedBy.doesNotContain=" + UPDATED_CHANGED_BY, "changedBy.doesNotContain=" + DEFAULT_CHANGED_BY);
    }

    @Test
    @Transactional
    void getAllAuditEventsByChangedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where changedAt equals to
        defaultAuditEventFiltering("changedAt.equals=" + DEFAULT_CHANGED_AT, "changedAt.equals=" + UPDATED_CHANGED_AT);
    }

    @Test
    @Transactional
    void getAllAuditEventsByChangedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where changedAt in
        defaultAuditEventFiltering("changedAt.in=" + DEFAULT_CHANGED_AT + "," + UPDATED_CHANGED_AT, "changedAt.in=" + UPDATED_CHANGED_AT);
    }

    @Test
    @Transactional
    void getAllAuditEventsByChangedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where changedAt is not null
        defaultAuditEventFiltering("changedAt.specified=true", "changedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllAuditEventsByIpAddressIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where ipAddress equals to
        defaultAuditEventFiltering("ipAddress.equals=" + DEFAULT_IP_ADDRESS, "ipAddress.equals=" + UPDATED_IP_ADDRESS);
    }

    @Test
    @Transactional
    void getAllAuditEventsByIpAddressIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where ipAddress in
        defaultAuditEventFiltering("ipAddress.in=" + DEFAULT_IP_ADDRESS + "," + UPDATED_IP_ADDRESS, "ipAddress.in=" + UPDATED_IP_ADDRESS);
    }

    @Test
    @Transactional
    void getAllAuditEventsByIpAddressIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where ipAddress is not null
        defaultAuditEventFiltering("ipAddress.specified=true", "ipAddress.specified=false");
    }

    @Test
    @Transactional
    void getAllAuditEventsByIpAddressContainsSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where ipAddress contains
        defaultAuditEventFiltering("ipAddress.contains=" + DEFAULT_IP_ADDRESS, "ipAddress.contains=" + UPDATED_IP_ADDRESS);
    }

    @Test
    @Transactional
    void getAllAuditEventsByIpAddressNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where ipAddress does not contain
        defaultAuditEventFiltering("ipAddress.doesNotContain=" + UPDATED_IP_ADDRESS, "ipAddress.doesNotContain=" + DEFAULT_IP_ADDRESS);
    }

    @Test
    @Transactional
    void getAllAuditEventsByUserAgentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where userAgent equals to
        defaultAuditEventFiltering("userAgent.equals=" + DEFAULT_USER_AGENT, "userAgent.equals=" + UPDATED_USER_AGENT);
    }

    @Test
    @Transactional
    void getAllAuditEventsByUserAgentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where userAgent in
        defaultAuditEventFiltering("userAgent.in=" + DEFAULT_USER_AGENT + "," + UPDATED_USER_AGENT, "userAgent.in=" + UPDATED_USER_AGENT);
    }

    @Test
    @Transactional
    void getAllAuditEventsByUserAgentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where userAgent is not null
        defaultAuditEventFiltering("userAgent.specified=true", "userAgent.specified=false");
    }

    @Test
    @Transactional
    void getAllAuditEventsByUserAgentContainsSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where userAgent contains
        defaultAuditEventFiltering("userAgent.contains=" + DEFAULT_USER_AGENT, "userAgent.contains=" + UPDATED_USER_AGENT);
    }

    @Test
    @Transactional
    void getAllAuditEventsByUserAgentNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        // Get all the auditEventList where userAgent does not contain
        defaultAuditEventFiltering("userAgent.doesNotContain=" + UPDATED_USER_AGENT, "userAgent.doesNotContain=" + DEFAULT_USER_AGENT);
    }

    private void defaultAuditEventFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultAuditEventShouldBeFound(shouldBeFound);
        defaultAuditEventShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultAuditEventShouldBeFound(String filter) throws Exception {
        restAuditEventMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(auditEvent.getId().intValue())))
            .andExpect(jsonPath("$.[*].entityName").value(hasItem(DEFAULT_ENTITY_NAME)))
            .andExpect(jsonPath("$.[*].entityId").value(hasItem(DEFAULT_ENTITY_ID)))
            .andExpect(jsonPath("$.[*].action").value(hasItem(DEFAULT_ACTION)))
            .andExpect(jsonPath("$.[*].oldValue").value(hasItem(DEFAULT_OLD_VALUE)))
            .andExpect(jsonPath("$.[*].newValue").value(hasItem(DEFAULT_NEW_VALUE)))
            .andExpect(jsonPath("$.[*].changedBy").value(hasItem(DEFAULT_CHANGED_BY)))
            .andExpect(jsonPath("$.[*].changedAt").value(hasItem(DEFAULT_CHANGED_AT.toString())))
            .andExpect(jsonPath("$.[*].ipAddress").value(hasItem(DEFAULT_IP_ADDRESS)))
            .andExpect(jsonPath("$.[*].userAgent").value(hasItem(DEFAULT_USER_AGENT)));

        // Check, that the count call also returns 1
        restAuditEventMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultAuditEventShouldNotBeFound(String filter) throws Exception {
        restAuditEventMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restAuditEventMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingAuditEvent() throws Exception {
        // Get the auditEvent
        restAuditEventMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAuditEvent() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the auditEvent
        AuditEvent updatedAuditEvent = auditEventRepository.findById(auditEvent.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAuditEvent are not directly saved in db
        em.detach(updatedAuditEvent);
        updatedAuditEvent
            .entityName(UPDATED_ENTITY_NAME)
            .entityId(UPDATED_ENTITY_ID)
            .action(UPDATED_ACTION)
            .oldValue(UPDATED_OLD_VALUE)
            .newValue(UPDATED_NEW_VALUE)
            .changedBy(UPDATED_CHANGED_BY)
            .changedAt(UPDATED_CHANGED_AT)
            .ipAddress(UPDATED_IP_ADDRESS)
            .userAgent(UPDATED_USER_AGENT);
        AuditEventDTO auditEventDTO = auditEventMapper.toDto(updatedAuditEvent);

        restAuditEventMockMvc
            .perform(
                put(ENTITY_API_URL_ID, auditEventDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(auditEventDTO))
            )
            .andExpect(status().isOk());

        // Validate the AuditEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAuditEventToMatchAllProperties(updatedAuditEvent);
    }

    @Test
    @Transactional
    void putNonExistingAuditEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        auditEvent.setId(longCount.incrementAndGet());

        // Create the AuditEvent
        AuditEventDTO auditEventDTO = auditEventMapper.toDto(auditEvent);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAuditEventMockMvc
            .perform(
                put(ENTITY_API_URL_ID, auditEventDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(auditEventDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AuditEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAuditEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        auditEvent.setId(longCount.incrementAndGet());

        // Create the AuditEvent
        AuditEventDTO auditEventDTO = auditEventMapper.toDto(auditEvent);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAuditEventMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(auditEventDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AuditEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAuditEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        auditEvent.setId(longCount.incrementAndGet());

        // Create the AuditEvent
        AuditEventDTO auditEventDTO = auditEventMapper.toDto(auditEvent);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAuditEventMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(auditEventDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AuditEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAuditEventWithPatch() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the auditEvent using partial update
        AuditEvent partialUpdatedAuditEvent = new AuditEvent();
        partialUpdatedAuditEvent.setId(auditEvent.getId());

        partialUpdatedAuditEvent.entityName(UPDATED_ENTITY_NAME).action(UPDATED_ACTION);

        restAuditEventMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAuditEvent.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAuditEvent))
            )
            .andExpect(status().isOk());

        // Validate the AuditEvent in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAuditEventUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAuditEvent, auditEvent),
            getPersistedAuditEvent(auditEvent)
        );
    }

    @Test
    @Transactional
    void fullUpdateAuditEventWithPatch() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the auditEvent using partial update
        AuditEvent partialUpdatedAuditEvent = new AuditEvent();
        partialUpdatedAuditEvent.setId(auditEvent.getId());

        partialUpdatedAuditEvent
            .entityName(UPDATED_ENTITY_NAME)
            .entityId(UPDATED_ENTITY_ID)
            .action(UPDATED_ACTION)
            .oldValue(UPDATED_OLD_VALUE)
            .newValue(UPDATED_NEW_VALUE)
            .changedBy(UPDATED_CHANGED_BY)
            .changedAt(UPDATED_CHANGED_AT)
            .ipAddress(UPDATED_IP_ADDRESS)
            .userAgent(UPDATED_USER_AGENT);

        restAuditEventMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAuditEvent.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAuditEvent))
            )
            .andExpect(status().isOk());

        // Validate the AuditEvent in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAuditEventUpdatableFieldsEquals(partialUpdatedAuditEvent, getPersistedAuditEvent(partialUpdatedAuditEvent));
    }

    @Test
    @Transactional
    void patchNonExistingAuditEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        auditEvent.setId(longCount.incrementAndGet());

        // Create the AuditEvent
        AuditEventDTO auditEventDTO = auditEventMapper.toDto(auditEvent);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAuditEventMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, auditEventDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(auditEventDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AuditEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAuditEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        auditEvent.setId(longCount.incrementAndGet());

        // Create the AuditEvent
        AuditEventDTO auditEventDTO = auditEventMapper.toDto(auditEvent);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAuditEventMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(auditEventDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AuditEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAuditEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        auditEvent.setId(longCount.incrementAndGet());

        // Create the AuditEvent
        AuditEventDTO auditEventDTO = auditEventMapper.toDto(auditEvent);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAuditEventMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(auditEventDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AuditEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAuditEvent() throws Exception {
        // Initialize the database
        insertedAuditEvent = auditEventRepository.saveAndFlush(auditEvent);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the auditEvent
        restAuditEventMockMvc
            .perform(delete(ENTITY_API_URL_ID, auditEvent.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return auditEventRepository.count();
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

    protected AuditEvent getPersistedAuditEvent(AuditEvent auditEvent) {
        return auditEventRepository.findById(auditEvent.getId()).orElseThrow();
    }

    protected void assertPersistedAuditEventToMatchAllProperties(AuditEvent expectedAuditEvent) {
        assertAuditEventAllPropertiesEquals(expectedAuditEvent, getPersistedAuditEvent(expectedAuditEvent));
    }

    protected void assertPersistedAuditEventToMatchUpdatableProperties(AuditEvent expectedAuditEvent) {
        assertAuditEventAllUpdatablePropertiesEquals(expectedAuditEvent, getPersistedAuditEvent(expectedAuditEvent));
    }
}
