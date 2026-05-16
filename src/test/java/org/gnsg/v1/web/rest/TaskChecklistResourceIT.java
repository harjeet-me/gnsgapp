package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.TaskChecklistAsserts.*;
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
import org.gnsg.v1.domain.TaskChecklist;
import org.gnsg.v1.domain.enumeration.TaskStatus;
import org.gnsg.v1.repository.TaskChecklistRepository;
import org.gnsg.v1.service.dto.TaskChecklistDTO;
import org.gnsg.v1.service.mapper.TaskChecklistMapper;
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
 * Integration tests for the {@link TaskChecklistResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class TaskChecklistResourceIT {

    private static final String DEFAULT_REFERENCE_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_REFERENCE_NO = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_NO = "BBBBBBBBBB";

    private static final String DEFAULT_TASK_NAME = "AAAAAAAAAA";
    private static final String UPDATED_TASK_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_TASK_CATEGORY = "AAAAAAAAAA";
    private static final String UPDATED_TASK_CATEGORY = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_DUE_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DUE_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_DUE_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_DUE_TIME = "AAAAAAAAAA";
    private static final String UPDATED_DUE_TIME = "BBBBBBBBBB";

    private static final String DEFAULT_ASSIGNED_TO = "AAAAAAAAAA";
    private static final String UPDATED_ASSIGNED_TO = "BBBBBBBBBB";

    private static final TaskStatus DEFAULT_STATUS = TaskStatus.PENDING;
    private static final TaskStatus UPDATED_STATUS = TaskStatus.IN_PROGRESS;

    private static final Instant DEFAULT_COMPLETED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_COMPLETED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_COMPLETED_BY = "AAAAAAAAAA";
    private static final String UPDATED_COMPLETED_BY = "BBBBBBBBBB";

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/task-checklists";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TaskChecklistRepository taskChecklistRepository;

    @Autowired
    private TaskChecklistMapper taskChecklistMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTaskChecklistMockMvc;

    private TaskChecklist taskChecklist;

    private TaskChecklist insertedTaskChecklist;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TaskChecklist createEntity() {
        return new TaskChecklist()
            .referenceType(DEFAULT_REFERENCE_TYPE)
            .referenceNo(DEFAULT_REFERENCE_NO)
            .taskName(DEFAULT_TASK_NAME)
            .taskCategory(DEFAULT_TASK_CATEGORY)
            .dueDate(DEFAULT_DUE_DATE)
            .dueTime(DEFAULT_DUE_TIME)
            .assignedTo(DEFAULT_ASSIGNED_TO)
            .status(DEFAULT_STATUS)
            .completedAt(DEFAULT_COMPLETED_AT)
            .completedBy(DEFAULT_COMPLETED_BY)
            .notes(DEFAULT_NOTES)
            .createdDate(DEFAULT_CREATED_DATE)
            .createdBy(DEFAULT_CREATED_BY);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TaskChecklist createUpdatedEntity() {
        return new TaskChecklist()
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .taskName(UPDATED_TASK_NAME)
            .taskCategory(UPDATED_TASK_CATEGORY)
            .dueDate(UPDATED_DUE_DATE)
            .dueTime(UPDATED_DUE_TIME)
            .assignedTo(UPDATED_ASSIGNED_TO)
            .status(UPDATED_STATUS)
            .completedAt(UPDATED_COMPLETED_AT)
            .completedBy(UPDATED_COMPLETED_BY)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
    }

    @BeforeEach
    void initTest() {
        taskChecklist = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTaskChecklist != null) {
            taskChecklistRepository.delete(insertedTaskChecklist);
            insertedTaskChecklist = null;
        }
    }

    @Test
    @Transactional
    void createTaskChecklist() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TaskChecklist
        TaskChecklistDTO taskChecklistDTO = taskChecklistMapper.toDto(taskChecklist);
        var returnedTaskChecklistDTO = om.readValue(
            restTaskChecklistMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(taskChecklistDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TaskChecklistDTO.class
        );

        // Validate the TaskChecklist in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTaskChecklist = taskChecklistMapper.toEntity(returnedTaskChecklistDTO);
        assertTaskChecklistUpdatableFieldsEquals(returnedTaskChecklist, getPersistedTaskChecklist(returnedTaskChecklist));

        insertedTaskChecklist = returnedTaskChecklist;
    }

    @Test
    @Transactional
    void createTaskChecklistWithExistingId() throws Exception {
        // Create the TaskChecklist with an existing ID
        taskChecklist.setId(1L);
        TaskChecklistDTO taskChecklistDTO = taskChecklistMapper.toDto(taskChecklist);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTaskChecklistMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(taskChecklistDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TaskChecklist in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkTaskNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        taskChecklist.setTaskName(null);

        // Create the TaskChecklist, which fails.
        TaskChecklistDTO taskChecklistDTO = taskChecklistMapper.toDto(taskChecklist);

        restTaskChecklistMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(taskChecklistDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        taskChecklist.setStatus(null);

        // Create the TaskChecklist, which fails.
        TaskChecklistDTO taskChecklistDTO = taskChecklistMapper.toDto(taskChecklist);

        restTaskChecklistMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(taskChecklistDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTaskChecklists() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList
        restTaskChecklistMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(taskChecklist.getId().intValue())))
            .andExpect(jsonPath("$.[*].referenceType").value(hasItem(DEFAULT_REFERENCE_TYPE)))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].taskName").value(hasItem(DEFAULT_TASK_NAME)))
            .andExpect(jsonPath("$.[*].taskCategory").value(hasItem(DEFAULT_TASK_CATEGORY)))
            .andExpect(jsonPath("$.[*].dueDate").value(hasItem(DEFAULT_DUE_DATE.toString())))
            .andExpect(jsonPath("$.[*].dueTime").value(hasItem(DEFAULT_DUE_TIME)))
            .andExpect(jsonPath("$.[*].assignedTo").value(hasItem(DEFAULT_ASSIGNED_TO)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].completedAt").value(hasItem(DEFAULT_COMPLETED_AT.toString())))
            .andExpect(jsonPath("$.[*].completedBy").value(hasItem(DEFAULT_COMPLETED_BY)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));
    }

    @Test
    @Transactional
    void getTaskChecklist() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get the taskChecklist
        restTaskChecklistMockMvc
            .perform(get(ENTITY_API_URL_ID, taskChecklist.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(taskChecklist.getId().intValue()))
            .andExpect(jsonPath("$.referenceType").value(DEFAULT_REFERENCE_TYPE))
            .andExpect(jsonPath("$.referenceNo").value(DEFAULT_REFERENCE_NO))
            .andExpect(jsonPath("$.taskName").value(DEFAULT_TASK_NAME))
            .andExpect(jsonPath("$.taskCategory").value(DEFAULT_TASK_CATEGORY))
            .andExpect(jsonPath("$.dueDate").value(DEFAULT_DUE_DATE.toString()))
            .andExpect(jsonPath("$.dueTime").value(DEFAULT_DUE_TIME))
            .andExpect(jsonPath("$.assignedTo").value(DEFAULT_ASSIGNED_TO))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.completedAt").value(DEFAULT_COMPLETED_AT.toString()))
            .andExpect(jsonPath("$.completedBy").value(DEFAULT_COMPLETED_BY))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY));
    }

    @Test
    @Transactional
    void getTaskChecklistsByIdFiltering() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        Long id = taskChecklist.getId();

        defaultTaskChecklistFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultTaskChecklistFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultTaskChecklistFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByReferenceTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where referenceType equals to
        defaultTaskChecklistFiltering("referenceType.equals=" + DEFAULT_REFERENCE_TYPE, "referenceType.equals=" + UPDATED_REFERENCE_TYPE);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByReferenceTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where referenceType in
        defaultTaskChecklistFiltering(
            "referenceType.in=" + DEFAULT_REFERENCE_TYPE + "," + UPDATED_REFERENCE_TYPE,
            "referenceType.in=" + UPDATED_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByReferenceTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where referenceType is not null
        defaultTaskChecklistFiltering("referenceType.specified=true", "referenceType.specified=false");
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByReferenceTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where referenceType contains
        defaultTaskChecklistFiltering(
            "referenceType.contains=" + DEFAULT_REFERENCE_TYPE,
            "referenceType.contains=" + UPDATED_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByReferenceTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where referenceType does not contain
        defaultTaskChecklistFiltering(
            "referenceType.doesNotContain=" + UPDATED_REFERENCE_TYPE,
            "referenceType.doesNotContain=" + DEFAULT_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByReferenceNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where referenceNo equals to
        defaultTaskChecklistFiltering("referenceNo.equals=" + DEFAULT_REFERENCE_NO, "referenceNo.equals=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByReferenceNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where referenceNo in
        defaultTaskChecklistFiltering(
            "referenceNo.in=" + DEFAULT_REFERENCE_NO + "," + UPDATED_REFERENCE_NO,
            "referenceNo.in=" + UPDATED_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByReferenceNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where referenceNo is not null
        defaultTaskChecklistFiltering("referenceNo.specified=true", "referenceNo.specified=false");
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByReferenceNoContainsSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where referenceNo contains
        defaultTaskChecklistFiltering("referenceNo.contains=" + DEFAULT_REFERENCE_NO, "referenceNo.contains=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByReferenceNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where referenceNo does not contain
        defaultTaskChecklistFiltering(
            "referenceNo.doesNotContain=" + UPDATED_REFERENCE_NO,
            "referenceNo.doesNotContain=" + DEFAULT_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByTaskNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where taskName equals to
        defaultTaskChecklistFiltering("taskName.equals=" + DEFAULT_TASK_NAME, "taskName.equals=" + UPDATED_TASK_NAME);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByTaskNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where taskName in
        defaultTaskChecklistFiltering("taskName.in=" + DEFAULT_TASK_NAME + "," + UPDATED_TASK_NAME, "taskName.in=" + UPDATED_TASK_NAME);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByTaskNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where taskName is not null
        defaultTaskChecklistFiltering("taskName.specified=true", "taskName.specified=false");
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByTaskNameContainsSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where taskName contains
        defaultTaskChecklistFiltering("taskName.contains=" + DEFAULT_TASK_NAME, "taskName.contains=" + UPDATED_TASK_NAME);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByTaskNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where taskName does not contain
        defaultTaskChecklistFiltering("taskName.doesNotContain=" + UPDATED_TASK_NAME, "taskName.doesNotContain=" + DEFAULT_TASK_NAME);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByTaskCategoryIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where taskCategory equals to
        defaultTaskChecklistFiltering("taskCategory.equals=" + DEFAULT_TASK_CATEGORY, "taskCategory.equals=" + UPDATED_TASK_CATEGORY);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByTaskCategoryIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where taskCategory in
        defaultTaskChecklistFiltering(
            "taskCategory.in=" + DEFAULT_TASK_CATEGORY + "," + UPDATED_TASK_CATEGORY,
            "taskCategory.in=" + UPDATED_TASK_CATEGORY
        );
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByTaskCategoryIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where taskCategory is not null
        defaultTaskChecklistFiltering("taskCategory.specified=true", "taskCategory.specified=false");
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByTaskCategoryContainsSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where taskCategory contains
        defaultTaskChecklistFiltering("taskCategory.contains=" + DEFAULT_TASK_CATEGORY, "taskCategory.contains=" + UPDATED_TASK_CATEGORY);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByTaskCategoryNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where taskCategory does not contain
        defaultTaskChecklistFiltering(
            "taskCategory.doesNotContain=" + UPDATED_TASK_CATEGORY,
            "taskCategory.doesNotContain=" + DEFAULT_TASK_CATEGORY
        );
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByDueDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where dueDate equals to
        defaultTaskChecklistFiltering("dueDate.equals=" + DEFAULT_DUE_DATE, "dueDate.equals=" + UPDATED_DUE_DATE);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByDueDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where dueDate in
        defaultTaskChecklistFiltering("dueDate.in=" + DEFAULT_DUE_DATE + "," + UPDATED_DUE_DATE, "dueDate.in=" + UPDATED_DUE_DATE);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByDueDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where dueDate is not null
        defaultTaskChecklistFiltering("dueDate.specified=true", "dueDate.specified=false");
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByDueDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where dueDate is greater than or equal to
        defaultTaskChecklistFiltering("dueDate.greaterThanOrEqual=" + DEFAULT_DUE_DATE, "dueDate.greaterThanOrEqual=" + UPDATED_DUE_DATE);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByDueDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where dueDate is less than or equal to
        defaultTaskChecklistFiltering("dueDate.lessThanOrEqual=" + DEFAULT_DUE_DATE, "dueDate.lessThanOrEqual=" + SMALLER_DUE_DATE);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByDueDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where dueDate is less than
        defaultTaskChecklistFiltering("dueDate.lessThan=" + UPDATED_DUE_DATE, "dueDate.lessThan=" + DEFAULT_DUE_DATE);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByDueDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where dueDate is greater than
        defaultTaskChecklistFiltering("dueDate.greaterThan=" + SMALLER_DUE_DATE, "dueDate.greaterThan=" + DEFAULT_DUE_DATE);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByDueTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where dueTime equals to
        defaultTaskChecklistFiltering("dueTime.equals=" + DEFAULT_DUE_TIME, "dueTime.equals=" + UPDATED_DUE_TIME);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByDueTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where dueTime in
        defaultTaskChecklistFiltering("dueTime.in=" + DEFAULT_DUE_TIME + "," + UPDATED_DUE_TIME, "dueTime.in=" + UPDATED_DUE_TIME);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByDueTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where dueTime is not null
        defaultTaskChecklistFiltering("dueTime.specified=true", "dueTime.specified=false");
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByDueTimeContainsSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where dueTime contains
        defaultTaskChecklistFiltering("dueTime.contains=" + DEFAULT_DUE_TIME, "dueTime.contains=" + UPDATED_DUE_TIME);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByDueTimeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where dueTime does not contain
        defaultTaskChecklistFiltering("dueTime.doesNotContain=" + UPDATED_DUE_TIME, "dueTime.doesNotContain=" + DEFAULT_DUE_TIME);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByAssignedToIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where assignedTo equals to
        defaultTaskChecklistFiltering("assignedTo.equals=" + DEFAULT_ASSIGNED_TO, "assignedTo.equals=" + UPDATED_ASSIGNED_TO);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByAssignedToIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where assignedTo in
        defaultTaskChecklistFiltering(
            "assignedTo.in=" + DEFAULT_ASSIGNED_TO + "," + UPDATED_ASSIGNED_TO,
            "assignedTo.in=" + UPDATED_ASSIGNED_TO
        );
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByAssignedToIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where assignedTo is not null
        defaultTaskChecklistFiltering("assignedTo.specified=true", "assignedTo.specified=false");
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByAssignedToContainsSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where assignedTo contains
        defaultTaskChecklistFiltering("assignedTo.contains=" + DEFAULT_ASSIGNED_TO, "assignedTo.contains=" + UPDATED_ASSIGNED_TO);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByAssignedToNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where assignedTo does not contain
        defaultTaskChecklistFiltering(
            "assignedTo.doesNotContain=" + UPDATED_ASSIGNED_TO,
            "assignedTo.doesNotContain=" + DEFAULT_ASSIGNED_TO
        );
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where status equals to
        defaultTaskChecklistFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where status in
        defaultTaskChecklistFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where status is not null
        defaultTaskChecklistFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByCompletedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where completedAt equals to
        defaultTaskChecklistFiltering("completedAt.equals=" + DEFAULT_COMPLETED_AT, "completedAt.equals=" + UPDATED_COMPLETED_AT);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByCompletedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where completedAt in
        defaultTaskChecklistFiltering(
            "completedAt.in=" + DEFAULT_COMPLETED_AT + "," + UPDATED_COMPLETED_AT,
            "completedAt.in=" + UPDATED_COMPLETED_AT
        );
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByCompletedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where completedAt is not null
        defaultTaskChecklistFiltering("completedAt.specified=true", "completedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByCompletedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where completedBy equals to
        defaultTaskChecklistFiltering("completedBy.equals=" + DEFAULT_COMPLETED_BY, "completedBy.equals=" + UPDATED_COMPLETED_BY);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByCompletedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where completedBy in
        defaultTaskChecklistFiltering(
            "completedBy.in=" + DEFAULT_COMPLETED_BY + "," + UPDATED_COMPLETED_BY,
            "completedBy.in=" + UPDATED_COMPLETED_BY
        );
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByCompletedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where completedBy is not null
        defaultTaskChecklistFiltering("completedBy.specified=true", "completedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByCompletedByContainsSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where completedBy contains
        defaultTaskChecklistFiltering("completedBy.contains=" + DEFAULT_COMPLETED_BY, "completedBy.contains=" + UPDATED_COMPLETED_BY);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByCompletedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where completedBy does not contain
        defaultTaskChecklistFiltering(
            "completedBy.doesNotContain=" + UPDATED_COMPLETED_BY,
            "completedBy.doesNotContain=" + DEFAULT_COMPLETED_BY
        );
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where createdDate equals to
        defaultTaskChecklistFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where createdDate in
        defaultTaskChecklistFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where createdDate is not null
        defaultTaskChecklistFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where createdBy equals to
        defaultTaskChecklistFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where createdBy in
        defaultTaskChecklistFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where createdBy is not null
        defaultTaskChecklistFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where createdBy contains
        defaultTaskChecklistFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllTaskChecklistsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        // Get all the taskChecklistList where createdBy does not contain
        defaultTaskChecklistFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    private void defaultTaskChecklistFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultTaskChecklistShouldBeFound(shouldBeFound);
        defaultTaskChecklistShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultTaskChecklistShouldBeFound(String filter) throws Exception {
        restTaskChecklistMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(taskChecklist.getId().intValue())))
            .andExpect(jsonPath("$.[*].referenceType").value(hasItem(DEFAULT_REFERENCE_TYPE)))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].taskName").value(hasItem(DEFAULT_TASK_NAME)))
            .andExpect(jsonPath("$.[*].taskCategory").value(hasItem(DEFAULT_TASK_CATEGORY)))
            .andExpect(jsonPath("$.[*].dueDate").value(hasItem(DEFAULT_DUE_DATE.toString())))
            .andExpect(jsonPath("$.[*].dueTime").value(hasItem(DEFAULT_DUE_TIME)))
            .andExpect(jsonPath("$.[*].assignedTo").value(hasItem(DEFAULT_ASSIGNED_TO)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].completedAt").value(hasItem(DEFAULT_COMPLETED_AT.toString())))
            .andExpect(jsonPath("$.[*].completedBy").value(hasItem(DEFAULT_COMPLETED_BY)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));

        // Check, that the count call also returns 1
        restTaskChecklistMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultTaskChecklistShouldNotBeFound(String filter) throws Exception {
        restTaskChecklistMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restTaskChecklistMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingTaskChecklist() throws Exception {
        // Get the taskChecklist
        restTaskChecklistMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTaskChecklist() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the taskChecklist
        TaskChecklist updatedTaskChecklist = taskChecklistRepository.findById(taskChecklist.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTaskChecklist are not directly saved in db
        em.detach(updatedTaskChecklist);
        updatedTaskChecklist
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .taskName(UPDATED_TASK_NAME)
            .taskCategory(UPDATED_TASK_CATEGORY)
            .dueDate(UPDATED_DUE_DATE)
            .dueTime(UPDATED_DUE_TIME)
            .assignedTo(UPDATED_ASSIGNED_TO)
            .status(UPDATED_STATUS)
            .completedAt(UPDATED_COMPLETED_AT)
            .completedBy(UPDATED_COMPLETED_BY)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
        TaskChecklistDTO taskChecklistDTO = taskChecklistMapper.toDto(updatedTaskChecklist);

        restTaskChecklistMockMvc
            .perform(
                put(ENTITY_API_URL_ID, taskChecklistDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(taskChecklistDTO))
            )
            .andExpect(status().isOk());

        // Validate the TaskChecklist in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTaskChecklistToMatchAllProperties(updatedTaskChecklist);
    }

    @Test
    @Transactional
    void putNonExistingTaskChecklist() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        taskChecklist.setId(longCount.incrementAndGet());

        // Create the TaskChecklist
        TaskChecklistDTO taskChecklistDTO = taskChecklistMapper.toDto(taskChecklist);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTaskChecklistMockMvc
            .perform(
                put(ENTITY_API_URL_ID, taskChecklistDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(taskChecklistDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TaskChecklist in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTaskChecklist() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        taskChecklist.setId(longCount.incrementAndGet());

        // Create the TaskChecklist
        TaskChecklistDTO taskChecklistDTO = taskChecklistMapper.toDto(taskChecklist);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTaskChecklistMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(taskChecklistDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TaskChecklist in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTaskChecklist() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        taskChecklist.setId(longCount.incrementAndGet());

        // Create the TaskChecklist
        TaskChecklistDTO taskChecklistDTO = taskChecklistMapper.toDto(taskChecklist);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTaskChecklistMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(taskChecklistDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TaskChecklist in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTaskChecklistWithPatch() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the taskChecklist using partial update
        TaskChecklist partialUpdatedTaskChecklist = new TaskChecklist();
        partialUpdatedTaskChecklist.setId(taskChecklist.getId());

        partialUpdatedTaskChecklist
            .referenceNo(UPDATED_REFERENCE_NO)
            .taskName(UPDATED_TASK_NAME)
            .dueDate(UPDATED_DUE_DATE)
            .completedBy(UPDATED_COMPLETED_BY)
            .notes(UPDATED_NOTES)
            .createdBy(UPDATED_CREATED_BY);

        restTaskChecklistMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTaskChecklist.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTaskChecklist))
            )
            .andExpect(status().isOk());

        // Validate the TaskChecklist in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTaskChecklistUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTaskChecklist, taskChecklist),
            getPersistedTaskChecklist(taskChecklist)
        );
    }

    @Test
    @Transactional
    void fullUpdateTaskChecklistWithPatch() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the taskChecklist using partial update
        TaskChecklist partialUpdatedTaskChecklist = new TaskChecklist();
        partialUpdatedTaskChecklist.setId(taskChecklist.getId());

        partialUpdatedTaskChecklist
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .taskName(UPDATED_TASK_NAME)
            .taskCategory(UPDATED_TASK_CATEGORY)
            .dueDate(UPDATED_DUE_DATE)
            .dueTime(UPDATED_DUE_TIME)
            .assignedTo(UPDATED_ASSIGNED_TO)
            .status(UPDATED_STATUS)
            .completedAt(UPDATED_COMPLETED_AT)
            .completedBy(UPDATED_COMPLETED_BY)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);

        restTaskChecklistMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTaskChecklist.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTaskChecklist))
            )
            .andExpect(status().isOk());

        // Validate the TaskChecklist in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTaskChecklistUpdatableFieldsEquals(partialUpdatedTaskChecklist, getPersistedTaskChecklist(partialUpdatedTaskChecklist));
    }

    @Test
    @Transactional
    void patchNonExistingTaskChecklist() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        taskChecklist.setId(longCount.incrementAndGet());

        // Create the TaskChecklist
        TaskChecklistDTO taskChecklistDTO = taskChecklistMapper.toDto(taskChecklist);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTaskChecklistMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, taskChecklistDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(taskChecklistDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TaskChecklist in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTaskChecklist() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        taskChecklist.setId(longCount.incrementAndGet());

        // Create the TaskChecklist
        TaskChecklistDTO taskChecklistDTO = taskChecklistMapper.toDto(taskChecklist);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTaskChecklistMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(taskChecklistDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TaskChecklist in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTaskChecklist() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        taskChecklist.setId(longCount.incrementAndGet());

        // Create the TaskChecklist
        TaskChecklistDTO taskChecklistDTO = taskChecklistMapper.toDto(taskChecklist);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTaskChecklistMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(taskChecklistDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TaskChecklist in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTaskChecklist() throws Exception {
        // Initialize the database
        insertedTaskChecklist = taskChecklistRepository.saveAndFlush(taskChecklist);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the taskChecklist
        restTaskChecklistMockMvc
            .perform(delete(ENTITY_API_URL_ID, taskChecklist.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return taskChecklistRepository.count();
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

    protected TaskChecklist getPersistedTaskChecklist(TaskChecklist taskChecklist) {
        return taskChecklistRepository.findById(taskChecklist.getId()).orElseThrow();
    }

    protected void assertPersistedTaskChecklistToMatchAllProperties(TaskChecklist expectedTaskChecklist) {
        assertTaskChecklistAllPropertiesEquals(expectedTaskChecklist, getPersistedTaskChecklist(expectedTaskChecklist));
    }

    protected void assertPersistedTaskChecklistToMatchUpdatableProperties(TaskChecklist expectedTaskChecklist) {
        assertTaskChecklistAllUpdatablePropertiesEquals(expectedTaskChecklist, getPersistedTaskChecklist(expectedTaskChecklist));
    }
}
