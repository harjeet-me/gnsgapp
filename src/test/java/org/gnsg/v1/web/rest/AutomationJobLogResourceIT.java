package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.AutomationJobLogAsserts.*;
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
import org.gnsg.v1.domain.AutomationJobLog;
import org.gnsg.v1.domain.enumeration.AutomationStatus;
import org.gnsg.v1.repository.AutomationJobLogRepository;
import org.gnsg.v1.service.dto.AutomationJobLogDTO;
import org.gnsg.v1.service.mapper.AutomationJobLogMapper;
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
 * Integration tests for the {@link AutomationJobLogResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AutomationJobLogResourceIT {

    private static final String DEFAULT_JOB_NAME = "AAAAAAAAAA";
    private static final String UPDATED_JOB_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_JOB_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_JOB_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_REFERENCE_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_REFERENCE_NO = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_NO = "BBBBBBBBBB";

    private static final AutomationStatus DEFAULT_STATUS = AutomationStatus.PENDING;
    private static final AutomationStatus UPDATED_STATUS = AutomationStatus.RUNNING;

    private static final Instant DEFAULT_STARTED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_STARTED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_FINISHED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FINISHED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Integer DEFAULT_RECORDS_PROCESSED = 0;
    private static final Integer UPDATED_RECORDS_PROCESSED = 1;
    private static final Integer SMALLER_RECORDS_PROCESSED = 0 - 1;

    private static final Integer DEFAULT_SUCCESS_COUNT = 0;
    private static final Integer UPDATED_SUCCESS_COUNT = 1;
    private static final Integer SMALLER_SUCCESS_COUNT = 0 - 1;

    private static final Integer DEFAULT_FAILURE_COUNT = 0;
    private static final Integer UPDATED_FAILURE_COUNT = 1;
    private static final Integer SMALLER_FAILURE_COUNT = 0 - 1;

    private static final String DEFAULT_ERROR_MESSAGE = "AAAAAAAAAA";
    private static final String UPDATED_ERROR_MESSAGE = "BBBBBBBBBB";

    private static final String DEFAULT_EXTRA_DATA = "AAAAAAAAAA";
    private static final String UPDATED_EXTRA_DATA = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/automation-job-logs";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AutomationJobLogRepository automationJobLogRepository;

    @Autowired
    private AutomationJobLogMapper automationJobLogMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAutomationJobLogMockMvc;

    private AutomationJobLog automationJobLog;

    private AutomationJobLog insertedAutomationJobLog;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AutomationJobLog createEntity() {
        return new AutomationJobLog()
            .jobName(DEFAULT_JOB_NAME)
            .jobType(DEFAULT_JOB_TYPE)
            .referenceType(DEFAULT_REFERENCE_TYPE)
            .referenceNo(DEFAULT_REFERENCE_NO)
            .status(DEFAULT_STATUS)
            .startedAt(DEFAULT_STARTED_AT)
            .finishedAt(DEFAULT_FINISHED_AT)
            .recordsProcessed(DEFAULT_RECORDS_PROCESSED)
            .successCount(DEFAULT_SUCCESS_COUNT)
            .failureCount(DEFAULT_FAILURE_COUNT)
            .errorMessage(DEFAULT_ERROR_MESSAGE)
            .extraData(DEFAULT_EXTRA_DATA)
            .createdDate(DEFAULT_CREATED_DATE)
            .createdBy(DEFAULT_CREATED_BY);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AutomationJobLog createUpdatedEntity() {
        return new AutomationJobLog()
            .jobName(UPDATED_JOB_NAME)
            .jobType(UPDATED_JOB_TYPE)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .status(UPDATED_STATUS)
            .startedAt(UPDATED_STARTED_AT)
            .finishedAt(UPDATED_FINISHED_AT)
            .recordsProcessed(UPDATED_RECORDS_PROCESSED)
            .successCount(UPDATED_SUCCESS_COUNT)
            .failureCount(UPDATED_FAILURE_COUNT)
            .errorMessage(UPDATED_ERROR_MESSAGE)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
    }

    @BeforeEach
    void initTest() {
        automationJobLog = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAutomationJobLog != null) {
            automationJobLogRepository.delete(insertedAutomationJobLog);
            insertedAutomationJobLog = null;
        }
    }

    @Test
    @Transactional
    void createAutomationJobLog() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AutomationJobLog
        AutomationJobLogDTO automationJobLogDTO = automationJobLogMapper.toDto(automationJobLog);
        var returnedAutomationJobLogDTO = om.readValue(
            restAutomationJobLogMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(automationJobLogDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AutomationJobLogDTO.class
        );

        // Validate the AutomationJobLog in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAutomationJobLog = automationJobLogMapper.toEntity(returnedAutomationJobLogDTO);
        assertAutomationJobLogUpdatableFieldsEquals(returnedAutomationJobLog, getPersistedAutomationJobLog(returnedAutomationJobLog));

        insertedAutomationJobLog = returnedAutomationJobLog;
    }

    @Test
    @Transactional
    void createAutomationJobLogWithExistingId() throws Exception {
        // Create the AutomationJobLog with an existing ID
        automationJobLog.setId(1L);
        AutomationJobLogDTO automationJobLogDTO = automationJobLogMapper.toDto(automationJobLog);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAutomationJobLogMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(automationJobLogDTO)))
            .andExpect(status().isBadRequest());

        // Validate the AutomationJobLog in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkJobNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        automationJobLog.setJobName(null);

        // Create the AutomationJobLog, which fails.
        AutomationJobLogDTO automationJobLogDTO = automationJobLogMapper.toDto(automationJobLog);

        restAutomationJobLogMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(automationJobLogDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        automationJobLog.setStatus(null);

        // Create the AutomationJobLog, which fails.
        AutomationJobLogDTO automationJobLogDTO = automationJobLogMapper.toDto(automationJobLog);

        restAutomationJobLogMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(automationJobLogDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogs() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList
        restAutomationJobLogMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(automationJobLog.getId().intValue())))
            .andExpect(jsonPath("$.[*].jobName").value(hasItem(DEFAULT_JOB_NAME)))
            .andExpect(jsonPath("$.[*].jobType").value(hasItem(DEFAULT_JOB_TYPE)))
            .andExpect(jsonPath("$.[*].referenceType").value(hasItem(DEFAULT_REFERENCE_TYPE)))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].startedAt").value(hasItem(DEFAULT_STARTED_AT.toString())))
            .andExpect(jsonPath("$.[*].finishedAt").value(hasItem(DEFAULT_FINISHED_AT.toString())))
            .andExpect(jsonPath("$.[*].recordsProcessed").value(hasItem(DEFAULT_RECORDS_PROCESSED)))
            .andExpect(jsonPath("$.[*].successCount").value(hasItem(DEFAULT_SUCCESS_COUNT)))
            .andExpect(jsonPath("$.[*].failureCount").value(hasItem(DEFAULT_FAILURE_COUNT)))
            .andExpect(jsonPath("$.[*].errorMessage").value(hasItem(DEFAULT_ERROR_MESSAGE)))
            .andExpect(jsonPath("$.[*].extraData").value(hasItem(DEFAULT_EXTRA_DATA)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));
    }

    @Test
    @Transactional
    void getAutomationJobLog() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get the automationJobLog
        restAutomationJobLogMockMvc
            .perform(get(ENTITY_API_URL_ID, automationJobLog.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(automationJobLog.getId().intValue()))
            .andExpect(jsonPath("$.jobName").value(DEFAULT_JOB_NAME))
            .andExpect(jsonPath("$.jobType").value(DEFAULT_JOB_TYPE))
            .andExpect(jsonPath("$.referenceType").value(DEFAULT_REFERENCE_TYPE))
            .andExpect(jsonPath("$.referenceNo").value(DEFAULT_REFERENCE_NO))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.startedAt").value(DEFAULT_STARTED_AT.toString()))
            .andExpect(jsonPath("$.finishedAt").value(DEFAULT_FINISHED_AT.toString()))
            .andExpect(jsonPath("$.recordsProcessed").value(DEFAULT_RECORDS_PROCESSED))
            .andExpect(jsonPath("$.successCount").value(DEFAULT_SUCCESS_COUNT))
            .andExpect(jsonPath("$.failureCount").value(DEFAULT_FAILURE_COUNT))
            .andExpect(jsonPath("$.errorMessage").value(DEFAULT_ERROR_MESSAGE))
            .andExpect(jsonPath("$.extraData").value(DEFAULT_EXTRA_DATA))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY));
    }

    @Test
    @Transactional
    void getAutomationJobLogsByIdFiltering() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        Long id = automationJobLog.getId();

        defaultAutomationJobLogFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultAutomationJobLogFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultAutomationJobLogFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByJobNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where jobName equals to
        defaultAutomationJobLogFiltering("jobName.equals=" + DEFAULT_JOB_NAME, "jobName.equals=" + UPDATED_JOB_NAME);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByJobNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where jobName in
        defaultAutomationJobLogFiltering("jobName.in=" + DEFAULT_JOB_NAME + "," + UPDATED_JOB_NAME, "jobName.in=" + UPDATED_JOB_NAME);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByJobNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where jobName is not null
        defaultAutomationJobLogFiltering("jobName.specified=true", "jobName.specified=false");
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByJobNameContainsSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where jobName contains
        defaultAutomationJobLogFiltering("jobName.contains=" + DEFAULT_JOB_NAME, "jobName.contains=" + UPDATED_JOB_NAME);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByJobNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where jobName does not contain
        defaultAutomationJobLogFiltering("jobName.doesNotContain=" + UPDATED_JOB_NAME, "jobName.doesNotContain=" + DEFAULT_JOB_NAME);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByJobTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where jobType equals to
        defaultAutomationJobLogFiltering("jobType.equals=" + DEFAULT_JOB_TYPE, "jobType.equals=" + UPDATED_JOB_TYPE);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByJobTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where jobType in
        defaultAutomationJobLogFiltering("jobType.in=" + DEFAULT_JOB_TYPE + "," + UPDATED_JOB_TYPE, "jobType.in=" + UPDATED_JOB_TYPE);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByJobTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where jobType is not null
        defaultAutomationJobLogFiltering("jobType.specified=true", "jobType.specified=false");
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByJobTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where jobType contains
        defaultAutomationJobLogFiltering("jobType.contains=" + DEFAULT_JOB_TYPE, "jobType.contains=" + UPDATED_JOB_TYPE);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByJobTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where jobType does not contain
        defaultAutomationJobLogFiltering("jobType.doesNotContain=" + UPDATED_JOB_TYPE, "jobType.doesNotContain=" + DEFAULT_JOB_TYPE);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByReferenceTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where referenceType equals to
        defaultAutomationJobLogFiltering(
            "referenceType.equals=" + DEFAULT_REFERENCE_TYPE,
            "referenceType.equals=" + UPDATED_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByReferenceTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where referenceType in
        defaultAutomationJobLogFiltering(
            "referenceType.in=" + DEFAULT_REFERENCE_TYPE + "," + UPDATED_REFERENCE_TYPE,
            "referenceType.in=" + UPDATED_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByReferenceTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where referenceType is not null
        defaultAutomationJobLogFiltering("referenceType.specified=true", "referenceType.specified=false");
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByReferenceTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where referenceType contains
        defaultAutomationJobLogFiltering(
            "referenceType.contains=" + DEFAULT_REFERENCE_TYPE,
            "referenceType.contains=" + UPDATED_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByReferenceTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where referenceType does not contain
        defaultAutomationJobLogFiltering(
            "referenceType.doesNotContain=" + UPDATED_REFERENCE_TYPE,
            "referenceType.doesNotContain=" + DEFAULT_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByReferenceNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where referenceNo equals to
        defaultAutomationJobLogFiltering("referenceNo.equals=" + DEFAULT_REFERENCE_NO, "referenceNo.equals=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByReferenceNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where referenceNo in
        defaultAutomationJobLogFiltering(
            "referenceNo.in=" + DEFAULT_REFERENCE_NO + "," + UPDATED_REFERENCE_NO,
            "referenceNo.in=" + UPDATED_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByReferenceNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where referenceNo is not null
        defaultAutomationJobLogFiltering("referenceNo.specified=true", "referenceNo.specified=false");
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByReferenceNoContainsSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where referenceNo contains
        defaultAutomationJobLogFiltering("referenceNo.contains=" + DEFAULT_REFERENCE_NO, "referenceNo.contains=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByReferenceNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where referenceNo does not contain
        defaultAutomationJobLogFiltering(
            "referenceNo.doesNotContain=" + UPDATED_REFERENCE_NO,
            "referenceNo.doesNotContain=" + DEFAULT_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where status equals to
        defaultAutomationJobLogFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where status in
        defaultAutomationJobLogFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where status is not null
        defaultAutomationJobLogFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByStartedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where startedAt equals to
        defaultAutomationJobLogFiltering("startedAt.equals=" + DEFAULT_STARTED_AT, "startedAt.equals=" + UPDATED_STARTED_AT);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByStartedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where startedAt in
        defaultAutomationJobLogFiltering(
            "startedAt.in=" + DEFAULT_STARTED_AT + "," + UPDATED_STARTED_AT,
            "startedAt.in=" + UPDATED_STARTED_AT
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByStartedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where startedAt is not null
        defaultAutomationJobLogFiltering("startedAt.specified=true", "startedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByFinishedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where finishedAt equals to
        defaultAutomationJobLogFiltering("finishedAt.equals=" + DEFAULT_FINISHED_AT, "finishedAt.equals=" + UPDATED_FINISHED_AT);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByFinishedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where finishedAt in
        defaultAutomationJobLogFiltering(
            "finishedAt.in=" + DEFAULT_FINISHED_AT + "," + UPDATED_FINISHED_AT,
            "finishedAt.in=" + UPDATED_FINISHED_AT
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByFinishedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where finishedAt is not null
        defaultAutomationJobLogFiltering("finishedAt.specified=true", "finishedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByRecordsProcessedIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where recordsProcessed equals to
        defaultAutomationJobLogFiltering(
            "recordsProcessed.equals=" + DEFAULT_RECORDS_PROCESSED,
            "recordsProcessed.equals=" + UPDATED_RECORDS_PROCESSED
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByRecordsProcessedIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where recordsProcessed in
        defaultAutomationJobLogFiltering(
            "recordsProcessed.in=" + DEFAULT_RECORDS_PROCESSED + "," + UPDATED_RECORDS_PROCESSED,
            "recordsProcessed.in=" + UPDATED_RECORDS_PROCESSED
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByRecordsProcessedIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where recordsProcessed is not null
        defaultAutomationJobLogFiltering("recordsProcessed.specified=true", "recordsProcessed.specified=false");
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByRecordsProcessedIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where recordsProcessed is greater than or equal to
        defaultAutomationJobLogFiltering(
            "recordsProcessed.greaterThanOrEqual=" + DEFAULT_RECORDS_PROCESSED,
            "recordsProcessed.greaterThanOrEqual=" + UPDATED_RECORDS_PROCESSED
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByRecordsProcessedIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where recordsProcessed is less than or equal to
        defaultAutomationJobLogFiltering(
            "recordsProcessed.lessThanOrEqual=" + DEFAULT_RECORDS_PROCESSED,
            "recordsProcessed.lessThanOrEqual=" + SMALLER_RECORDS_PROCESSED
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByRecordsProcessedIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where recordsProcessed is less than
        defaultAutomationJobLogFiltering(
            "recordsProcessed.lessThan=" + UPDATED_RECORDS_PROCESSED,
            "recordsProcessed.lessThan=" + DEFAULT_RECORDS_PROCESSED
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByRecordsProcessedIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where recordsProcessed is greater than
        defaultAutomationJobLogFiltering(
            "recordsProcessed.greaterThan=" + SMALLER_RECORDS_PROCESSED,
            "recordsProcessed.greaterThan=" + DEFAULT_RECORDS_PROCESSED
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsBySuccessCountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where successCount equals to
        defaultAutomationJobLogFiltering("successCount.equals=" + DEFAULT_SUCCESS_COUNT, "successCount.equals=" + UPDATED_SUCCESS_COUNT);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsBySuccessCountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where successCount in
        defaultAutomationJobLogFiltering(
            "successCount.in=" + DEFAULT_SUCCESS_COUNT + "," + UPDATED_SUCCESS_COUNT,
            "successCount.in=" + UPDATED_SUCCESS_COUNT
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsBySuccessCountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where successCount is not null
        defaultAutomationJobLogFiltering("successCount.specified=true", "successCount.specified=false");
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsBySuccessCountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where successCount is greater than or equal to
        defaultAutomationJobLogFiltering(
            "successCount.greaterThanOrEqual=" + DEFAULT_SUCCESS_COUNT,
            "successCount.greaterThanOrEqual=" + UPDATED_SUCCESS_COUNT
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsBySuccessCountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where successCount is less than or equal to
        defaultAutomationJobLogFiltering(
            "successCount.lessThanOrEqual=" + DEFAULT_SUCCESS_COUNT,
            "successCount.lessThanOrEqual=" + SMALLER_SUCCESS_COUNT
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsBySuccessCountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where successCount is less than
        defaultAutomationJobLogFiltering(
            "successCount.lessThan=" + UPDATED_SUCCESS_COUNT,
            "successCount.lessThan=" + DEFAULT_SUCCESS_COUNT
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsBySuccessCountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where successCount is greater than
        defaultAutomationJobLogFiltering(
            "successCount.greaterThan=" + SMALLER_SUCCESS_COUNT,
            "successCount.greaterThan=" + DEFAULT_SUCCESS_COUNT
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByFailureCountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where failureCount equals to
        defaultAutomationJobLogFiltering("failureCount.equals=" + DEFAULT_FAILURE_COUNT, "failureCount.equals=" + UPDATED_FAILURE_COUNT);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByFailureCountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where failureCount in
        defaultAutomationJobLogFiltering(
            "failureCount.in=" + DEFAULT_FAILURE_COUNT + "," + UPDATED_FAILURE_COUNT,
            "failureCount.in=" + UPDATED_FAILURE_COUNT
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByFailureCountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where failureCount is not null
        defaultAutomationJobLogFiltering("failureCount.specified=true", "failureCount.specified=false");
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByFailureCountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where failureCount is greater than or equal to
        defaultAutomationJobLogFiltering(
            "failureCount.greaterThanOrEqual=" + DEFAULT_FAILURE_COUNT,
            "failureCount.greaterThanOrEqual=" + UPDATED_FAILURE_COUNT
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByFailureCountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where failureCount is less than or equal to
        defaultAutomationJobLogFiltering(
            "failureCount.lessThanOrEqual=" + DEFAULT_FAILURE_COUNT,
            "failureCount.lessThanOrEqual=" + SMALLER_FAILURE_COUNT
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByFailureCountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where failureCount is less than
        defaultAutomationJobLogFiltering(
            "failureCount.lessThan=" + UPDATED_FAILURE_COUNT,
            "failureCount.lessThan=" + DEFAULT_FAILURE_COUNT
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByFailureCountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where failureCount is greater than
        defaultAutomationJobLogFiltering(
            "failureCount.greaterThan=" + SMALLER_FAILURE_COUNT,
            "failureCount.greaterThan=" + DEFAULT_FAILURE_COUNT
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where createdDate equals to
        defaultAutomationJobLogFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where createdDate in
        defaultAutomationJobLogFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where createdDate is not null
        defaultAutomationJobLogFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where createdBy equals to
        defaultAutomationJobLogFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where createdBy in
        defaultAutomationJobLogFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where createdBy is not null
        defaultAutomationJobLogFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where createdBy contains
        defaultAutomationJobLogFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAutomationJobLogsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        // Get all the automationJobLogList where createdBy does not contain
        defaultAutomationJobLogFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    private void defaultAutomationJobLogFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultAutomationJobLogShouldBeFound(shouldBeFound);
        defaultAutomationJobLogShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultAutomationJobLogShouldBeFound(String filter) throws Exception {
        restAutomationJobLogMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(automationJobLog.getId().intValue())))
            .andExpect(jsonPath("$.[*].jobName").value(hasItem(DEFAULT_JOB_NAME)))
            .andExpect(jsonPath("$.[*].jobType").value(hasItem(DEFAULT_JOB_TYPE)))
            .andExpect(jsonPath("$.[*].referenceType").value(hasItem(DEFAULT_REFERENCE_TYPE)))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].startedAt").value(hasItem(DEFAULT_STARTED_AT.toString())))
            .andExpect(jsonPath("$.[*].finishedAt").value(hasItem(DEFAULT_FINISHED_AT.toString())))
            .andExpect(jsonPath("$.[*].recordsProcessed").value(hasItem(DEFAULT_RECORDS_PROCESSED)))
            .andExpect(jsonPath("$.[*].successCount").value(hasItem(DEFAULT_SUCCESS_COUNT)))
            .andExpect(jsonPath("$.[*].failureCount").value(hasItem(DEFAULT_FAILURE_COUNT)))
            .andExpect(jsonPath("$.[*].errorMessage").value(hasItem(DEFAULT_ERROR_MESSAGE)))
            .andExpect(jsonPath("$.[*].extraData").value(hasItem(DEFAULT_EXTRA_DATA)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));

        // Check, that the count call also returns 1
        restAutomationJobLogMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultAutomationJobLogShouldNotBeFound(String filter) throws Exception {
        restAutomationJobLogMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restAutomationJobLogMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingAutomationJobLog() throws Exception {
        // Get the automationJobLog
        restAutomationJobLogMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAutomationJobLog() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the automationJobLog
        AutomationJobLog updatedAutomationJobLog = automationJobLogRepository.findById(automationJobLog.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAutomationJobLog are not directly saved in db
        em.detach(updatedAutomationJobLog);
        updatedAutomationJobLog
            .jobName(UPDATED_JOB_NAME)
            .jobType(UPDATED_JOB_TYPE)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .status(UPDATED_STATUS)
            .startedAt(UPDATED_STARTED_AT)
            .finishedAt(UPDATED_FINISHED_AT)
            .recordsProcessed(UPDATED_RECORDS_PROCESSED)
            .successCount(UPDATED_SUCCESS_COUNT)
            .failureCount(UPDATED_FAILURE_COUNT)
            .errorMessage(UPDATED_ERROR_MESSAGE)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
        AutomationJobLogDTO automationJobLogDTO = automationJobLogMapper.toDto(updatedAutomationJobLog);

        restAutomationJobLogMockMvc
            .perform(
                put(ENTITY_API_URL_ID, automationJobLogDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(automationJobLogDTO))
            )
            .andExpect(status().isOk());

        // Validate the AutomationJobLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAutomationJobLogToMatchAllProperties(updatedAutomationJobLog);
    }

    @Test
    @Transactional
    void putNonExistingAutomationJobLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        automationJobLog.setId(longCount.incrementAndGet());

        // Create the AutomationJobLog
        AutomationJobLogDTO automationJobLogDTO = automationJobLogMapper.toDto(automationJobLog);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAutomationJobLogMockMvc
            .perform(
                put(ENTITY_API_URL_ID, automationJobLogDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(automationJobLogDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AutomationJobLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAutomationJobLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        automationJobLog.setId(longCount.incrementAndGet());

        // Create the AutomationJobLog
        AutomationJobLogDTO automationJobLogDTO = automationJobLogMapper.toDto(automationJobLog);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAutomationJobLogMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(automationJobLogDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AutomationJobLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAutomationJobLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        automationJobLog.setId(longCount.incrementAndGet());

        // Create the AutomationJobLog
        AutomationJobLogDTO automationJobLogDTO = automationJobLogMapper.toDto(automationJobLog);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAutomationJobLogMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(automationJobLogDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AutomationJobLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAutomationJobLogWithPatch() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the automationJobLog using partial update
        AutomationJobLog partialUpdatedAutomationJobLog = new AutomationJobLog();
        partialUpdatedAutomationJobLog.setId(automationJobLog.getId());

        partialUpdatedAutomationJobLog
            .jobName(UPDATED_JOB_NAME)
            .jobType(UPDATED_JOB_TYPE)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .status(UPDATED_STATUS)
            .startedAt(UPDATED_STARTED_AT)
            .successCount(UPDATED_SUCCESS_COUNT)
            .errorMessage(UPDATED_ERROR_MESSAGE)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE);

        restAutomationJobLogMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAutomationJobLog.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAutomationJobLog))
            )
            .andExpect(status().isOk());

        // Validate the AutomationJobLog in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAutomationJobLogUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAutomationJobLog, automationJobLog),
            getPersistedAutomationJobLog(automationJobLog)
        );
    }

    @Test
    @Transactional
    void fullUpdateAutomationJobLogWithPatch() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the automationJobLog using partial update
        AutomationJobLog partialUpdatedAutomationJobLog = new AutomationJobLog();
        partialUpdatedAutomationJobLog.setId(automationJobLog.getId());

        partialUpdatedAutomationJobLog
            .jobName(UPDATED_JOB_NAME)
            .jobType(UPDATED_JOB_TYPE)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .status(UPDATED_STATUS)
            .startedAt(UPDATED_STARTED_AT)
            .finishedAt(UPDATED_FINISHED_AT)
            .recordsProcessed(UPDATED_RECORDS_PROCESSED)
            .successCount(UPDATED_SUCCESS_COUNT)
            .failureCount(UPDATED_FAILURE_COUNT)
            .errorMessage(UPDATED_ERROR_MESSAGE)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);

        restAutomationJobLogMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAutomationJobLog.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAutomationJobLog))
            )
            .andExpect(status().isOk());

        // Validate the AutomationJobLog in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAutomationJobLogUpdatableFieldsEquals(
            partialUpdatedAutomationJobLog,
            getPersistedAutomationJobLog(partialUpdatedAutomationJobLog)
        );
    }

    @Test
    @Transactional
    void patchNonExistingAutomationJobLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        automationJobLog.setId(longCount.incrementAndGet());

        // Create the AutomationJobLog
        AutomationJobLogDTO automationJobLogDTO = automationJobLogMapper.toDto(automationJobLog);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAutomationJobLogMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, automationJobLogDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(automationJobLogDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AutomationJobLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAutomationJobLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        automationJobLog.setId(longCount.incrementAndGet());

        // Create the AutomationJobLog
        AutomationJobLogDTO automationJobLogDTO = automationJobLogMapper.toDto(automationJobLog);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAutomationJobLogMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(automationJobLogDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AutomationJobLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAutomationJobLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        automationJobLog.setId(longCount.incrementAndGet());

        // Create the AutomationJobLog
        AutomationJobLogDTO automationJobLogDTO = automationJobLogMapper.toDto(automationJobLog);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAutomationJobLogMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(automationJobLogDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AutomationJobLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAutomationJobLog() throws Exception {
        // Initialize the database
        insertedAutomationJobLog = automationJobLogRepository.saveAndFlush(automationJobLog);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the automationJobLog
        restAutomationJobLogMockMvc
            .perform(delete(ENTITY_API_URL_ID, automationJobLog.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return automationJobLogRepository.count();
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

    protected AutomationJobLog getPersistedAutomationJobLog(AutomationJobLog automationJobLog) {
        return automationJobLogRepository.findById(automationJobLog.getId()).orElseThrow();
    }

    protected void assertPersistedAutomationJobLogToMatchAllProperties(AutomationJobLog expectedAutomationJobLog) {
        assertAutomationJobLogAllPropertiesEquals(expectedAutomationJobLog, getPersistedAutomationJobLog(expectedAutomationJobLog));
    }

    protected void assertPersistedAutomationJobLogToMatchUpdatableProperties(AutomationJobLog expectedAutomationJobLog) {
        assertAutomationJobLogAllUpdatablePropertiesEquals(
            expectedAutomationJobLog,
            getPersistedAutomationJobLog(expectedAutomationJobLog)
        );
    }
}
