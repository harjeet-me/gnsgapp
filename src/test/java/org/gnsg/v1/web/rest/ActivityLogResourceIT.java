package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.ActivityLogAsserts.*;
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
import org.gnsg.v1.domain.ActivityLog;
import org.gnsg.v1.repository.ActivityLogRepository;
import org.gnsg.v1.service.dto.ActivityLogDTO;
import org.gnsg.v1.service.mapper.ActivityLogMapper;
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
 * Integration tests for the {@link ActivityLogResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ActivityLogResourceIT {

    private static final String DEFAULT_REFERENCE_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_REFERENCE_NO = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_NO = "BBBBBBBBBB";

    private static final String DEFAULT_ACTIVITY_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_ACTIVITY_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_PERFORMED_BY = "AAAAAAAAAA";
    private static final String UPDATED_PERFORMED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_PERFORMED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_PERFORMED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/activity-logs";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ActivityLogRepository activityLogRepository;

    @Autowired
    private ActivityLogMapper activityLogMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restActivityLogMockMvc;

    private ActivityLog activityLog;

    private ActivityLog insertedActivityLog;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ActivityLog createEntity() {
        return new ActivityLog()
            .referenceType(DEFAULT_REFERENCE_TYPE)
            .referenceNo(DEFAULT_REFERENCE_NO)
            .activityType(DEFAULT_ACTIVITY_TYPE)
            .description(DEFAULT_DESCRIPTION)
            .performedBy(DEFAULT_PERFORMED_BY)
            .performedAt(DEFAULT_PERFORMED_AT)
            .createdDate(DEFAULT_CREATED_DATE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ActivityLog createUpdatedEntity() {
        return new ActivityLog()
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .activityType(UPDATED_ACTIVITY_TYPE)
            .description(UPDATED_DESCRIPTION)
            .performedBy(UPDATED_PERFORMED_BY)
            .performedAt(UPDATED_PERFORMED_AT)
            .createdDate(UPDATED_CREATED_DATE);
    }

    @BeforeEach
    void initTest() {
        activityLog = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedActivityLog != null) {
            activityLogRepository.delete(insertedActivityLog);
            insertedActivityLog = null;
        }
    }

    @Test
    @Transactional
    void createActivityLog() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ActivityLog
        ActivityLogDTO activityLogDTO = activityLogMapper.toDto(activityLog);
        var returnedActivityLogDTO = om.readValue(
            restActivityLogMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(activityLogDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ActivityLogDTO.class
        );

        // Validate the ActivityLog in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedActivityLog = activityLogMapper.toEntity(returnedActivityLogDTO);
        assertActivityLogUpdatableFieldsEquals(returnedActivityLog, getPersistedActivityLog(returnedActivityLog));

        insertedActivityLog = returnedActivityLog;
    }

    @Test
    @Transactional
    void createActivityLogWithExistingId() throws Exception {
        // Create the ActivityLog with an existing ID
        activityLog.setId(1L);
        ActivityLogDTO activityLogDTO = activityLogMapper.toDto(activityLog);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restActivityLogMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(activityLogDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ActivityLog in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkActivityTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        activityLog.setActivityType(null);

        // Create the ActivityLog, which fails.
        ActivityLogDTO activityLogDTO = activityLogMapper.toDto(activityLog);

        restActivityLogMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(activityLogDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllActivityLogs() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList
        restActivityLogMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(activityLog.getId().intValue())))
            .andExpect(jsonPath("$.[*].referenceType").value(hasItem(DEFAULT_REFERENCE_TYPE)))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].activityType").value(hasItem(DEFAULT_ACTIVITY_TYPE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].performedBy").value(hasItem(DEFAULT_PERFORMED_BY)))
            .andExpect(jsonPath("$.[*].performedAt").value(hasItem(DEFAULT_PERFORMED_AT.toString())))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())));
    }

    @Test
    @Transactional
    void getActivityLog() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get the activityLog
        restActivityLogMockMvc
            .perform(get(ENTITY_API_URL_ID, activityLog.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(activityLog.getId().intValue()))
            .andExpect(jsonPath("$.referenceType").value(DEFAULT_REFERENCE_TYPE))
            .andExpect(jsonPath("$.referenceNo").value(DEFAULT_REFERENCE_NO))
            .andExpect(jsonPath("$.activityType").value(DEFAULT_ACTIVITY_TYPE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.performedBy").value(DEFAULT_PERFORMED_BY))
            .andExpect(jsonPath("$.performedAt").value(DEFAULT_PERFORMED_AT.toString()))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()));
    }

    @Test
    @Transactional
    void getActivityLogsByIdFiltering() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        Long id = activityLog.getId();

        defaultActivityLogFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultActivityLogFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultActivityLogFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllActivityLogsByReferenceTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where referenceType equals to
        defaultActivityLogFiltering("referenceType.equals=" + DEFAULT_REFERENCE_TYPE, "referenceType.equals=" + UPDATED_REFERENCE_TYPE);
    }

    @Test
    @Transactional
    void getAllActivityLogsByReferenceTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where referenceType in
        defaultActivityLogFiltering(
            "referenceType.in=" + DEFAULT_REFERENCE_TYPE + "," + UPDATED_REFERENCE_TYPE,
            "referenceType.in=" + UPDATED_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllActivityLogsByReferenceTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where referenceType is not null
        defaultActivityLogFiltering("referenceType.specified=true", "referenceType.specified=false");
    }

    @Test
    @Transactional
    void getAllActivityLogsByReferenceTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where referenceType contains
        defaultActivityLogFiltering("referenceType.contains=" + DEFAULT_REFERENCE_TYPE, "referenceType.contains=" + UPDATED_REFERENCE_TYPE);
    }

    @Test
    @Transactional
    void getAllActivityLogsByReferenceTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where referenceType does not contain
        defaultActivityLogFiltering(
            "referenceType.doesNotContain=" + UPDATED_REFERENCE_TYPE,
            "referenceType.doesNotContain=" + DEFAULT_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllActivityLogsByReferenceNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where referenceNo equals to
        defaultActivityLogFiltering("referenceNo.equals=" + DEFAULT_REFERENCE_NO, "referenceNo.equals=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllActivityLogsByReferenceNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where referenceNo in
        defaultActivityLogFiltering(
            "referenceNo.in=" + DEFAULT_REFERENCE_NO + "," + UPDATED_REFERENCE_NO,
            "referenceNo.in=" + UPDATED_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllActivityLogsByReferenceNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where referenceNo is not null
        defaultActivityLogFiltering("referenceNo.specified=true", "referenceNo.specified=false");
    }

    @Test
    @Transactional
    void getAllActivityLogsByReferenceNoContainsSomething() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where referenceNo contains
        defaultActivityLogFiltering("referenceNo.contains=" + DEFAULT_REFERENCE_NO, "referenceNo.contains=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllActivityLogsByReferenceNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where referenceNo does not contain
        defaultActivityLogFiltering(
            "referenceNo.doesNotContain=" + UPDATED_REFERENCE_NO,
            "referenceNo.doesNotContain=" + DEFAULT_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllActivityLogsByActivityTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where activityType equals to
        defaultActivityLogFiltering("activityType.equals=" + DEFAULT_ACTIVITY_TYPE, "activityType.equals=" + UPDATED_ACTIVITY_TYPE);
    }

    @Test
    @Transactional
    void getAllActivityLogsByActivityTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where activityType in
        defaultActivityLogFiltering(
            "activityType.in=" + DEFAULT_ACTIVITY_TYPE + "," + UPDATED_ACTIVITY_TYPE,
            "activityType.in=" + UPDATED_ACTIVITY_TYPE
        );
    }

    @Test
    @Transactional
    void getAllActivityLogsByActivityTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where activityType is not null
        defaultActivityLogFiltering("activityType.specified=true", "activityType.specified=false");
    }

    @Test
    @Transactional
    void getAllActivityLogsByActivityTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where activityType contains
        defaultActivityLogFiltering("activityType.contains=" + DEFAULT_ACTIVITY_TYPE, "activityType.contains=" + UPDATED_ACTIVITY_TYPE);
    }

    @Test
    @Transactional
    void getAllActivityLogsByActivityTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where activityType does not contain
        defaultActivityLogFiltering(
            "activityType.doesNotContain=" + UPDATED_ACTIVITY_TYPE,
            "activityType.doesNotContain=" + DEFAULT_ACTIVITY_TYPE
        );
    }

    @Test
    @Transactional
    void getAllActivityLogsByPerformedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where performedBy equals to
        defaultActivityLogFiltering("performedBy.equals=" + DEFAULT_PERFORMED_BY, "performedBy.equals=" + UPDATED_PERFORMED_BY);
    }

    @Test
    @Transactional
    void getAllActivityLogsByPerformedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where performedBy in
        defaultActivityLogFiltering(
            "performedBy.in=" + DEFAULT_PERFORMED_BY + "," + UPDATED_PERFORMED_BY,
            "performedBy.in=" + UPDATED_PERFORMED_BY
        );
    }

    @Test
    @Transactional
    void getAllActivityLogsByPerformedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where performedBy is not null
        defaultActivityLogFiltering("performedBy.specified=true", "performedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllActivityLogsByPerformedByContainsSomething() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where performedBy contains
        defaultActivityLogFiltering("performedBy.contains=" + DEFAULT_PERFORMED_BY, "performedBy.contains=" + UPDATED_PERFORMED_BY);
    }

    @Test
    @Transactional
    void getAllActivityLogsByPerformedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where performedBy does not contain
        defaultActivityLogFiltering(
            "performedBy.doesNotContain=" + UPDATED_PERFORMED_BY,
            "performedBy.doesNotContain=" + DEFAULT_PERFORMED_BY
        );
    }

    @Test
    @Transactional
    void getAllActivityLogsByPerformedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where performedAt equals to
        defaultActivityLogFiltering("performedAt.equals=" + DEFAULT_PERFORMED_AT, "performedAt.equals=" + UPDATED_PERFORMED_AT);
    }

    @Test
    @Transactional
    void getAllActivityLogsByPerformedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where performedAt in
        defaultActivityLogFiltering(
            "performedAt.in=" + DEFAULT_PERFORMED_AT + "," + UPDATED_PERFORMED_AT,
            "performedAt.in=" + UPDATED_PERFORMED_AT
        );
    }

    @Test
    @Transactional
    void getAllActivityLogsByPerformedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where performedAt is not null
        defaultActivityLogFiltering("performedAt.specified=true", "performedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllActivityLogsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where createdDate equals to
        defaultActivityLogFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllActivityLogsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where createdDate in
        defaultActivityLogFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllActivityLogsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        // Get all the activityLogList where createdDate is not null
        defaultActivityLogFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    private void defaultActivityLogFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultActivityLogShouldBeFound(shouldBeFound);
        defaultActivityLogShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultActivityLogShouldBeFound(String filter) throws Exception {
        restActivityLogMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(activityLog.getId().intValue())))
            .andExpect(jsonPath("$.[*].referenceType").value(hasItem(DEFAULT_REFERENCE_TYPE)))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].activityType").value(hasItem(DEFAULT_ACTIVITY_TYPE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].performedBy").value(hasItem(DEFAULT_PERFORMED_BY)))
            .andExpect(jsonPath("$.[*].performedAt").value(hasItem(DEFAULT_PERFORMED_AT.toString())))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())));

        // Check, that the count call also returns 1
        restActivityLogMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultActivityLogShouldNotBeFound(String filter) throws Exception {
        restActivityLogMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restActivityLogMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingActivityLog() throws Exception {
        // Get the activityLog
        restActivityLogMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingActivityLog() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the activityLog
        ActivityLog updatedActivityLog = activityLogRepository.findById(activityLog.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedActivityLog are not directly saved in db
        em.detach(updatedActivityLog);
        updatedActivityLog
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .activityType(UPDATED_ACTIVITY_TYPE)
            .description(UPDATED_DESCRIPTION)
            .performedBy(UPDATED_PERFORMED_BY)
            .performedAt(UPDATED_PERFORMED_AT)
            .createdDate(UPDATED_CREATED_DATE);
        ActivityLogDTO activityLogDTO = activityLogMapper.toDto(updatedActivityLog);

        restActivityLogMockMvc
            .perform(
                put(ENTITY_API_URL_ID, activityLogDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(activityLogDTO))
            )
            .andExpect(status().isOk());

        // Validate the ActivityLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedActivityLogToMatchAllProperties(updatedActivityLog);
    }

    @Test
    @Transactional
    void putNonExistingActivityLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        activityLog.setId(longCount.incrementAndGet());

        // Create the ActivityLog
        ActivityLogDTO activityLogDTO = activityLogMapper.toDto(activityLog);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restActivityLogMockMvc
            .perform(
                put(ENTITY_API_URL_ID, activityLogDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(activityLogDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ActivityLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchActivityLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        activityLog.setId(longCount.incrementAndGet());

        // Create the ActivityLog
        ActivityLogDTO activityLogDTO = activityLogMapper.toDto(activityLog);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restActivityLogMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(activityLogDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ActivityLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamActivityLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        activityLog.setId(longCount.incrementAndGet());

        // Create the ActivityLog
        ActivityLogDTO activityLogDTO = activityLogMapper.toDto(activityLog);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restActivityLogMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(activityLogDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ActivityLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateActivityLogWithPatch() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the activityLog using partial update
        ActivityLog partialUpdatedActivityLog = new ActivityLog();
        partialUpdatedActivityLog.setId(activityLog.getId());

        partialUpdatedActivityLog.performedBy(UPDATED_PERFORMED_BY).createdDate(UPDATED_CREATED_DATE);

        restActivityLogMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedActivityLog.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedActivityLog))
            )
            .andExpect(status().isOk());

        // Validate the ActivityLog in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertActivityLogUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedActivityLog, activityLog),
            getPersistedActivityLog(activityLog)
        );
    }

    @Test
    @Transactional
    void fullUpdateActivityLogWithPatch() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the activityLog using partial update
        ActivityLog partialUpdatedActivityLog = new ActivityLog();
        partialUpdatedActivityLog.setId(activityLog.getId());

        partialUpdatedActivityLog
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .activityType(UPDATED_ACTIVITY_TYPE)
            .description(UPDATED_DESCRIPTION)
            .performedBy(UPDATED_PERFORMED_BY)
            .performedAt(UPDATED_PERFORMED_AT)
            .createdDate(UPDATED_CREATED_DATE);

        restActivityLogMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedActivityLog.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedActivityLog))
            )
            .andExpect(status().isOk());

        // Validate the ActivityLog in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertActivityLogUpdatableFieldsEquals(partialUpdatedActivityLog, getPersistedActivityLog(partialUpdatedActivityLog));
    }

    @Test
    @Transactional
    void patchNonExistingActivityLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        activityLog.setId(longCount.incrementAndGet());

        // Create the ActivityLog
        ActivityLogDTO activityLogDTO = activityLogMapper.toDto(activityLog);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restActivityLogMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, activityLogDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(activityLogDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ActivityLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchActivityLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        activityLog.setId(longCount.incrementAndGet());

        // Create the ActivityLog
        ActivityLogDTO activityLogDTO = activityLogMapper.toDto(activityLog);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restActivityLogMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(activityLogDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ActivityLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamActivityLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        activityLog.setId(longCount.incrementAndGet());

        // Create the ActivityLog
        ActivityLogDTO activityLogDTO = activityLogMapper.toDto(activityLog);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restActivityLogMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(activityLogDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ActivityLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteActivityLog() throws Exception {
        // Initialize the database
        insertedActivityLog = activityLogRepository.saveAndFlush(activityLog);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the activityLog
        restActivityLogMockMvc
            .perform(delete(ENTITY_API_URL_ID, activityLog.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return activityLogRepository.count();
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

    protected ActivityLog getPersistedActivityLog(ActivityLog activityLog) {
        return activityLogRepository.findById(activityLog.getId()).orElseThrow();
    }

    protected void assertPersistedActivityLogToMatchAllProperties(ActivityLog expectedActivityLog) {
        assertActivityLogAllPropertiesEquals(expectedActivityLog, getPersistedActivityLog(expectedActivityLog));
    }

    protected void assertPersistedActivityLogToMatchUpdatableProperties(ActivityLog expectedActivityLog) {
        assertActivityLogAllUpdatablePropertiesEquals(expectedActivityLog, getPersistedActivityLog(expectedActivityLog));
    }
}
