package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.RecurringProgramAsserts.*;
import static org.gnsg.v1.web.rest.TestUtil.createUpdateProxyForBean;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.gnsg.v1.IntegrationTest;
import org.gnsg.v1.domain.Location;
import org.gnsg.v1.domain.ProgramDefinition;
import org.gnsg.v1.domain.RecurringProgram;
import org.gnsg.v1.domain.enumeration.BookingCategory;
import org.gnsg.v1.domain.enumeration.RecurrenceFrequency;
import org.gnsg.v1.repository.RecurringProgramRepository;
import org.gnsg.v1.service.RecurringProgramService;
import org.gnsg.v1.service.dto.RecurringProgramDTO;
import org.gnsg.v1.service.mapper.RecurringProgramMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link RecurringProgramResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class RecurringProgramResourceIT {

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final BookingCategory DEFAULT_CATEGORY = BookingCategory.AKHAND_PATH;
    private static final BookingCategory UPDATED_CATEGORY = BookingCategory.SEHAJ_PATH;

    private static final RecurrenceFrequency DEFAULT_FREQUENCY = RecurrenceFrequency.DAILY;
    private static final RecurrenceFrequency UPDATED_FREQUENCY = RecurrenceFrequency.WEEKLY;

    private static final LocalDate DEFAULT_START_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_START_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_START_DATE = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_END_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_END_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_END_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_START_TIME = "AAAAAAAAAA";
    private static final String UPDATED_START_TIME = "BBBBBBBBBB";

    private static final String DEFAULT_END_TIME = "AAAAAAAAAA";
    private static final String UPDATED_END_TIME = "BBBBBBBBBB";

    private static final String DEFAULT_LOCATION_TEXT = "AAAAAAAAAA";
    private static final String UPDATED_LOCATION_TEXT = "BBBBBBBBBB";

    private static final Boolean DEFAULT_AUTO_CREATE_BOOKING = false;
    private static final Boolean UPDATED_AUTO_CREATE_BOOKING = true;

    private static final LocalDate DEFAULT_NEXT_RUN_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_NEXT_RUN_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_NEXT_RUN_DATE = LocalDate.ofEpochDay(-1L);

    private static final Boolean DEFAULT_ACTIVE = false;
    private static final Boolean UPDATED_ACTIVE = true;

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final String DEFAULT_EXTRA_DATA = "AAAAAAAAAA";
    private static final String UPDATED_EXTRA_DATA = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/recurring-programs";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private RecurringProgramRepository recurringProgramRepository;

    @Mock
    private RecurringProgramRepository recurringProgramRepositoryMock;

    @Autowired
    private RecurringProgramMapper recurringProgramMapper;

    @Mock
    private RecurringProgramService recurringProgramServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRecurringProgramMockMvc;

    private RecurringProgram recurringProgram;

    private RecurringProgram insertedRecurringProgram;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RecurringProgram createEntity() {
        return new RecurringProgram()
            .name(DEFAULT_NAME)
            .category(DEFAULT_CATEGORY)
            .frequency(DEFAULT_FREQUENCY)
            .startDate(DEFAULT_START_DATE)
            .endDate(DEFAULT_END_DATE)
            .startTime(DEFAULT_START_TIME)
            .endTime(DEFAULT_END_TIME)
            .locationText(DEFAULT_LOCATION_TEXT)
            .autoCreateBooking(DEFAULT_AUTO_CREATE_BOOKING)
            .nextRunDate(DEFAULT_NEXT_RUN_DATE)
            .active(DEFAULT_ACTIVE)
            .notes(DEFAULT_NOTES)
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
    public static RecurringProgram createUpdatedEntity() {
        return new RecurringProgram()
            .name(UPDATED_NAME)
            .category(UPDATED_CATEGORY)
            .frequency(UPDATED_FREQUENCY)
            .startDate(UPDATED_START_DATE)
            .endDate(UPDATED_END_DATE)
            .startTime(UPDATED_START_TIME)
            .endTime(UPDATED_END_TIME)
            .locationText(UPDATED_LOCATION_TEXT)
            .autoCreateBooking(UPDATED_AUTO_CREATE_BOOKING)
            .nextRunDate(UPDATED_NEXT_RUN_DATE)
            .active(UPDATED_ACTIVE)
            .notes(UPDATED_NOTES)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
    }

    @BeforeEach
    void initTest() {
        recurringProgram = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedRecurringProgram != null) {
            recurringProgramRepository.delete(insertedRecurringProgram);
            insertedRecurringProgram = null;
        }
    }

    @Test
    @Transactional
    void createRecurringProgram() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the RecurringProgram
        RecurringProgramDTO recurringProgramDTO = recurringProgramMapper.toDto(recurringProgram);
        var returnedRecurringProgramDTO = om.readValue(
            restRecurringProgramMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(recurringProgramDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            RecurringProgramDTO.class
        );

        // Validate the RecurringProgram in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedRecurringProgram = recurringProgramMapper.toEntity(returnedRecurringProgramDTO);
        assertRecurringProgramUpdatableFieldsEquals(returnedRecurringProgram, getPersistedRecurringProgram(returnedRecurringProgram));

        insertedRecurringProgram = returnedRecurringProgram;
    }

    @Test
    @Transactional
    void createRecurringProgramWithExistingId() throws Exception {
        // Create the RecurringProgram with an existing ID
        recurringProgram.setId(1L);
        RecurringProgramDTO recurringProgramDTO = recurringProgramMapper.toDto(recurringProgram);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restRecurringProgramMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(recurringProgramDTO)))
            .andExpect(status().isBadRequest());

        // Validate the RecurringProgram in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        recurringProgram.setName(null);

        // Create the RecurringProgram, which fails.
        RecurringProgramDTO recurringProgramDTO = recurringProgramMapper.toDto(recurringProgram);

        restRecurringProgramMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(recurringProgramDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCategoryIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        recurringProgram.setCategory(null);

        // Create the RecurringProgram, which fails.
        RecurringProgramDTO recurringProgramDTO = recurringProgramMapper.toDto(recurringProgram);

        restRecurringProgramMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(recurringProgramDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFrequencyIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        recurringProgram.setFrequency(null);

        // Create the RecurringProgram, which fails.
        RecurringProgramDTO recurringProgramDTO = recurringProgramMapper.toDto(recurringProgram);

        restRecurringProgramMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(recurringProgramDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStartDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        recurringProgram.setStartDate(null);

        // Create the RecurringProgram, which fails.
        RecurringProgramDTO recurringProgramDTO = recurringProgramMapper.toDto(recurringProgram);

        restRecurringProgramMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(recurringProgramDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllRecurringPrograms() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList
        restRecurringProgramMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(recurringProgram.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].category").value(hasItem(DEFAULT_CATEGORY.toString())))
            .andExpect(jsonPath("$.[*].frequency").value(hasItem(DEFAULT_FREQUENCY.toString())))
            .andExpect(jsonPath("$.[*].startDate").value(hasItem(DEFAULT_START_DATE.toString())))
            .andExpect(jsonPath("$.[*].endDate").value(hasItem(DEFAULT_END_DATE.toString())))
            .andExpect(jsonPath("$.[*].startTime").value(hasItem(DEFAULT_START_TIME)))
            .andExpect(jsonPath("$.[*].endTime").value(hasItem(DEFAULT_END_TIME)))
            .andExpect(jsonPath("$.[*].locationText").value(hasItem(DEFAULT_LOCATION_TEXT)))
            .andExpect(jsonPath("$.[*].autoCreateBooking").value(hasItem(DEFAULT_AUTO_CREATE_BOOKING)))
            .andExpect(jsonPath("$.[*].nextRunDate").value(hasItem(DEFAULT_NEXT_RUN_DATE.toString())))
            .andExpect(jsonPath("$.[*].active").value(hasItem(DEFAULT_ACTIVE)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].extraData").value(hasItem(DEFAULT_EXTRA_DATA)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRecurringProgramsWithEagerRelationshipsIsEnabled() throws Exception {
        when(recurringProgramServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRecurringProgramMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(recurringProgramServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRecurringProgramsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(recurringProgramServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRecurringProgramMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(recurringProgramRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getRecurringProgram() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get the recurringProgram
        restRecurringProgramMockMvc
            .perform(get(ENTITY_API_URL_ID, recurringProgram.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(recurringProgram.getId().intValue()))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.category").value(DEFAULT_CATEGORY.toString()))
            .andExpect(jsonPath("$.frequency").value(DEFAULT_FREQUENCY.toString()))
            .andExpect(jsonPath("$.startDate").value(DEFAULT_START_DATE.toString()))
            .andExpect(jsonPath("$.endDate").value(DEFAULT_END_DATE.toString()))
            .andExpect(jsonPath("$.startTime").value(DEFAULT_START_TIME))
            .andExpect(jsonPath("$.endTime").value(DEFAULT_END_TIME))
            .andExpect(jsonPath("$.locationText").value(DEFAULT_LOCATION_TEXT))
            .andExpect(jsonPath("$.autoCreateBooking").value(DEFAULT_AUTO_CREATE_BOOKING))
            .andExpect(jsonPath("$.nextRunDate").value(DEFAULT_NEXT_RUN_DATE.toString()))
            .andExpect(jsonPath("$.active").value(DEFAULT_ACTIVE))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES))
            .andExpect(jsonPath("$.extraData").value(DEFAULT_EXTRA_DATA))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY));
    }

    @Test
    @Transactional
    void getRecurringProgramsByIdFiltering() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        Long id = recurringProgram.getId();

        defaultRecurringProgramFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultRecurringProgramFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultRecurringProgramFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where name equals to
        defaultRecurringProgramFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where name in
        defaultRecurringProgramFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where name is not null
        defaultRecurringProgramFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where name contains
        defaultRecurringProgramFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where name does not contain
        defaultRecurringProgramFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByCategoryIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where category equals to
        defaultRecurringProgramFiltering("category.equals=" + DEFAULT_CATEGORY, "category.equals=" + UPDATED_CATEGORY);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByCategoryIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where category in
        defaultRecurringProgramFiltering("category.in=" + DEFAULT_CATEGORY + "," + UPDATED_CATEGORY, "category.in=" + UPDATED_CATEGORY);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByCategoryIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where category is not null
        defaultRecurringProgramFiltering("category.specified=true", "category.specified=false");
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByFrequencyIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where frequency equals to
        defaultRecurringProgramFiltering("frequency.equals=" + DEFAULT_FREQUENCY, "frequency.equals=" + UPDATED_FREQUENCY);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByFrequencyIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where frequency in
        defaultRecurringProgramFiltering(
            "frequency.in=" + DEFAULT_FREQUENCY + "," + UPDATED_FREQUENCY,
            "frequency.in=" + UPDATED_FREQUENCY
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByFrequencyIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where frequency is not null
        defaultRecurringProgramFiltering("frequency.specified=true", "frequency.specified=false");
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByStartDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where startDate equals to
        defaultRecurringProgramFiltering("startDate.equals=" + DEFAULT_START_DATE, "startDate.equals=" + UPDATED_START_DATE);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByStartDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where startDate in
        defaultRecurringProgramFiltering(
            "startDate.in=" + DEFAULT_START_DATE + "," + UPDATED_START_DATE,
            "startDate.in=" + UPDATED_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByStartDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where startDate is not null
        defaultRecurringProgramFiltering("startDate.specified=true", "startDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByStartDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where startDate is greater than or equal to
        defaultRecurringProgramFiltering(
            "startDate.greaterThanOrEqual=" + DEFAULT_START_DATE,
            "startDate.greaterThanOrEqual=" + UPDATED_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByStartDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where startDate is less than or equal to
        defaultRecurringProgramFiltering(
            "startDate.lessThanOrEqual=" + DEFAULT_START_DATE,
            "startDate.lessThanOrEqual=" + SMALLER_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByStartDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where startDate is less than
        defaultRecurringProgramFiltering("startDate.lessThan=" + UPDATED_START_DATE, "startDate.lessThan=" + DEFAULT_START_DATE);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByStartDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where startDate is greater than
        defaultRecurringProgramFiltering("startDate.greaterThan=" + SMALLER_START_DATE, "startDate.greaterThan=" + DEFAULT_START_DATE);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByEndDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where endDate equals to
        defaultRecurringProgramFiltering("endDate.equals=" + DEFAULT_END_DATE, "endDate.equals=" + UPDATED_END_DATE);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByEndDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where endDate in
        defaultRecurringProgramFiltering("endDate.in=" + DEFAULT_END_DATE + "," + UPDATED_END_DATE, "endDate.in=" + UPDATED_END_DATE);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByEndDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where endDate is not null
        defaultRecurringProgramFiltering("endDate.specified=true", "endDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByEndDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where endDate is greater than or equal to
        defaultRecurringProgramFiltering(
            "endDate.greaterThanOrEqual=" + DEFAULT_END_DATE,
            "endDate.greaterThanOrEqual=" + UPDATED_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByEndDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where endDate is less than or equal to
        defaultRecurringProgramFiltering("endDate.lessThanOrEqual=" + DEFAULT_END_DATE, "endDate.lessThanOrEqual=" + SMALLER_END_DATE);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByEndDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where endDate is less than
        defaultRecurringProgramFiltering("endDate.lessThan=" + UPDATED_END_DATE, "endDate.lessThan=" + DEFAULT_END_DATE);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByEndDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where endDate is greater than
        defaultRecurringProgramFiltering("endDate.greaterThan=" + SMALLER_END_DATE, "endDate.greaterThan=" + DEFAULT_END_DATE);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByStartTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where startTime equals to
        defaultRecurringProgramFiltering("startTime.equals=" + DEFAULT_START_TIME, "startTime.equals=" + UPDATED_START_TIME);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByStartTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where startTime in
        defaultRecurringProgramFiltering(
            "startTime.in=" + DEFAULT_START_TIME + "," + UPDATED_START_TIME,
            "startTime.in=" + UPDATED_START_TIME
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByStartTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where startTime is not null
        defaultRecurringProgramFiltering("startTime.specified=true", "startTime.specified=false");
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByStartTimeContainsSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where startTime contains
        defaultRecurringProgramFiltering("startTime.contains=" + DEFAULT_START_TIME, "startTime.contains=" + UPDATED_START_TIME);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByStartTimeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where startTime does not contain
        defaultRecurringProgramFiltering(
            "startTime.doesNotContain=" + UPDATED_START_TIME,
            "startTime.doesNotContain=" + DEFAULT_START_TIME
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByEndTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where endTime equals to
        defaultRecurringProgramFiltering("endTime.equals=" + DEFAULT_END_TIME, "endTime.equals=" + UPDATED_END_TIME);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByEndTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where endTime in
        defaultRecurringProgramFiltering("endTime.in=" + DEFAULT_END_TIME + "," + UPDATED_END_TIME, "endTime.in=" + UPDATED_END_TIME);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByEndTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where endTime is not null
        defaultRecurringProgramFiltering("endTime.specified=true", "endTime.specified=false");
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByEndTimeContainsSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where endTime contains
        defaultRecurringProgramFiltering("endTime.contains=" + DEFAULT_END_TIME, "endTime.contains=" + UPDATED_END_TIME);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByEndTimeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where endTime does not contain
        defaultRecurringProgramFiltering("endTime.doesNotContain=" + UPDATED_END_TIME, "endTime.doesNotContain=" + DEFAULT_END_TIME);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByLocationTextIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where locationText equals to
        defaultRecurringProgramFiltering("locationText.equals=" + DEFAULT_LOCATION_TEXT, "locationText.equals=" + UPDATED_LOCATION_TEXT);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByLocationTextIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where locationText in
        defaultRecurringProgramFiltering(
            "locationText.in=" + DEFAULT_LOCATION_TEXT + "," + UPDATED_LOCATION_TEXT,
            "locationText.in=" + UPDATED_LOCATION_TEXT
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByLocationTextIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where locationText is not null
        defaultRecurringProgramFiltering("locationText.specified=true", "locationText.specified=false");
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByLocationTextContainsSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where locationText contains
        defaultRecurringProgramFiltering(
            "locationText.contains=" + DEFAULT_LOCATION_TEXT,
            "locationText.contains=" + UPDATED_LOCATION_TEXT
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByLocationTextNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where locationText does not contain
        defaultRecurringProgramFiltering(
            "locationText.doesNotContain=" + UPDATED_LOCATION_TEXT,
            "locationText.doesNotContain=" + DEFAULT_LOCATION_TEXT
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByAutoCreateBookingIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where autoCreateBooking equals to
        defaultRecurringProgramFiltering(
            "autoCreateBooking.equals=" + DEFAULT_AUTO_CREATE_BOOKING,
            "autoCreateBooking.equals=" + UPDATED_AUTO_CREATE_BOOKING
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByAutoCreateBookingIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where autoCreateBooking in
        defaultRecurringProgramFiltering(
            "autoCreateBooking.in=" + DEFAULT_AUTO_CREATE_BOOKING + "," + UPDATED_AUTO_CREATE_BOOKING,
            "autoCreateBooking.in=" + UPDATED_AUTO_CREATE_BOOKING
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByAutoCreateBookingIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where autoCreateBooking is not null
        defaultRecurringProgramFiltering("autoCreateBooking.specified=true", "autoCreateBooking.specified=false");
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByNextRunDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where nextRunDate equals to
        defaultRecurringProgramFiltering("nextRunDate.equals=" + DEFAULT_NEXT_RUN_DATE, "nextRunDate.equals=" + UPDATED_NEXT_RUN_DATE);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByNextRunDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where nextRunDate in
        defaultRecurringProgramFiltering(
            "nextRunDate.in=" + DEFAULT_NEXT_RUN_DATE + "," + UPDATED_NEXT_RUN_DATE,
            "nextRunDate.in=" + UPDATED_NEXT_RUN_DATE
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByNextRunDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where nextRunDate is not null
        defaultRecurringProgramFiltering("nextRunDate.specified=true", "nextRunDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByNextRunDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where nextRunDate is greater than or equal to
        defaultRecurringProgramFiltering(
            "nextRunDate.greaterThanOrEqual=" + DEFAULT_NEXT_RUN_DATE,
            "nextRunDate.greaterThanOrEqual=" + UPDATED_NEXT_RUN_DATE
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByNextRunDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where nextRunDate is less than or equal to
        defaultRecurringProgramFiltering(
            "nextRunDate.lessThanOrEqual=" + DEFAULT_NEXT_RUN_DATE,
            "nextRunDate.lessThanOrEqual=" + SMALLER_NEXT_RUN_DATE
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByNextRunDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where nextRunDate is less than
        defaultRecurringProgramFiltering("nextRunDate.lessThan=" + UPDATED_NEXT_RUN_DATE, "nextRunDate.lessThan=" + DEFAULT_NEXT_RUN_DATE);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByNextRunDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where nextRunDate is greater than
        defaultRecurringProgramFiltering(
            "nextRunDate.greaterThan=" + SMALLER_NEXT_RUN_DATE,
            "nextRunDate.greaterThan=" + DEFAULT_NEXT_RUN_DATE
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByActiveIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where active equals to
        defaultRecurringProgramFiltering("active.equals=" + DEFAULT_ACTIVE, "active.equals=" + UPDATED_ACTIVE);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByActiveIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where active in
        defaultRecurringProgramFiltering("active.in=" + DEFAULT_ACTIVE + "," + UPDATED_ACTIVE, "active.in=" + UPDATED_ACTIVE);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByActiveIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where active is not null
        defaultRecurringProgramFiltering("active.specified=true", "active.specified=false");
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where createdDate equals to
        defaultRecurringProgramFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where createdDate in
        defaultRecurringProgramFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where createdDate is not null
        defaultRecurringProgramFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where createdBy equals to
        defaultRecurringProgramFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where createdBy in
        defaultRecurringProgramFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where createdBy is not null
        defaultRecurringProgramFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where createdBy contains
        defaultRecurringProgramFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        // Get all the recurringProgramList where createdBy does not contain
        defaultRecurringProgramFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByProgramDefinitionIsEqualToSomething() throws Exception {
        ProgramDefinition programDefinition;
        if (TestUtil.findAll(em, ProgramDefinition.class).isEmpty()) {
            recurringProgramRepository.saveAndFlush(recurringProgram);
            programDefinition = ProgramDefinitionResourceIT.createEntity();
        } else {
            programDefinition = TestUtil.findAll(em, ProgramDefinition.class).get(0);
        }
        em.persist(programDefinition);
        em.flush();
        recurringProgram.setProgramDefinition(programDefinition);
        recurringProgramRepository.saveAndFlush(recurringProgram);
        Long programDefinitionId = programDefinition.getId();
        // Get all the recurringProgramList where programDefinition equals to programDefinitionId
        defaultRecurringProgramShouldBeFound("programDefinitionId.equals=" + programDefinitionId);

        // Get all the recurringProgramList where programDefinition equals to (programDefinitionId + 1)
        defaultRecurringProgramShouldNotBeFound("programDefinitionId.equals=" + (programDefinitionId + 1));
    }

    @Test
    @Transactional
    void getAllRecurringProgramsByLocationIsEqualToSomething() throws Exception {
        Location location;
        if (TestUtil.findAll(em, Location.class).isEmpty()) {
            recurringProgramRepository.saveAndFlush(recurringProgram);
            location = LocationResourceIT.createEntity();
        } else {
            location = TestUtil.findAll(em, Location.class).get(0);
        }
        em.persist(location);
        em.flush();
        recurringProgram.setLocation(location);
        recurringProgramRepository.saveAndFlush(recurringProgram);
        Long locationId = location.getId();
        // Get all the recurringProgramList where location equals to locationId
        defaultRecurringProgramShouldBeFound("locationId.equals=" + locationId);

        // Get all the recurringProgramList where location equals to (locationId + 1)
        defaultRecurringProgramShouldNotBeFound("locationId.equals=" + (locationId + 1));
    }

    private void defaultRecurringProgramFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultRecurringProgramShouldBeFound(shouldBeFound);
        defaultRecurringProgramShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultRecurringProgramShouldBeFound(String filter) throws Exception {
        restRecurringProgramMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(recurringProgram.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].category").value(hasItem(DEFAULT_CATEGORY.toString())))
            .andExpect(jsonPath("$.[*].frequency").value(hasItem(DEFAULT_FREQUENCY.toString())))
            .andExpect(jsonPath("$.[*].startDate").value(hasItem(DEFAULT_START_DATE.toString())))
            .andExpect(jsonPath("$.[*].endDate").value(hasItem(DEFAULT_END_DATE.toString())))
            .andExpect(jsonPath("$.[*].startTime").value(hasItem(DEFAULT_START_TIME)))
            .andExpect(jsonPath("$.[*].endTime").value(hasItem(DEFAULT_END_TIME)))
            .andExpect(jsonPath("$.[*].locationText").value(hasItem(DEFAULT_LOCATION_TEXT)))
            .andExpect(jsonPath("$.[*].autoCreateBooking").value(hasItem(DEFAULT_AUTO_CREATE_BOOKING)))
            .andExpect(jsonPath("$.[*].nextRunDate").value(hasItem(DEFAULT_NEXT_RUN_DATE.toString())))
            .andExpect(jsonPath("$.[*].active").value(hasItem(DEFAULT_ACTIVE)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].extraData").value(hasItem(DEFAULT_EXTRA_DATA)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));

        // Check, that the count call also returns 1
        restRecurringProgramMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultRecurringProgramShouldNotBeFound(String filter) throws Exception {
        restRecurringProgramMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restRecurringProgramMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingRecurringProgram() throws Exception {
        // Get the recurringProgram
        restRecurringProgramMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRecurringProgram() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the recurringProgram
        RecurringProgram updatedRecurringProgram = recurringProgramRepository.findById(recurringProgram.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedRecurringProgram are not directly saved in db
        em.detach(updatedRecurringProgram);
        updatedRecurringProgram
            .name(UPDATED_NAME)
            .category(UPDATED_CATEGORY)
            .frequency(UPDATED_FREQUENCY)
            .startDate(UPDATED_START_DATE)
            .endDate(UPDATED_END_DATE)
            .startTime(UPDATED_START_TIME)
            .endTime(UPDATED_END_TIME)
            .locationText(UPDATED_LOCATION_TEXT)
            .autoCreateBooking(UPDATED_AUTO_CREATE_BOOKING)
            .nextRunDate(UPDATED_NEXT_RUN_DATE)
            .active(UPDATED_ACTIVE)
            .notes(UPDATED_NOTES)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
        RecurringProgramDTO recurringProgramDTO = recurringProgramMapper.toDto(updatedRecurringProgram);

        restRecurringProgramMockMvc
            .perform(
                put(ENTITY_API_URL_ID, recurringProgramDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(recurringProgramDTO))
            )
            .andExpect(status().isOk());

        // Validate the RecurringProgram in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedRecurringProgramToMatchAllProperties(updatedRecurringProgram);
    }

    @Test
    @Transactional
    void putNonExistingRecurringProgram() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        recurringProgram.setId(longCount.incrementAndGet());

        // Create the RecurringProgram
        RecurringProgramDTO recurringProgramDTO = recurringProgramMapper.toDto(recurringProgram);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRecurringProgramMockMvc
            .perform(
                put(ENTITY_API_URL_ID, recurringProgramDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(recurringProgramDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecurringProgram in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRecurringProgram() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        recurringProgram.setId(longCount.incrementAndGet());

        // Create the RecurringProgram
        RecurringProgramDTO recurringProgramDTO = recurringProgramMapper.toDto(recurringProgram);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecurringProgramMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(recurringProgramDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecurringProgram in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRecurringProgram() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        recurringProgram.setId(longCount.incrementAndGet());

        // Create the RecurringProgram
        RecurringProgramDTO recurringProgramDTO = recurringProgramMapper.toDto(recurringProgram);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecurringProgramMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(recurringProgramDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RecurringProgram in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRecurringProgramWithPatch() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the recurringProgram using partial update
        RecurringProgram partialUpdatedRecurringProgram = new RecurringProgram();
        partialUpdatedRecurringProgram.setId(recurringProgram.getId());

        partialUpdatedRecurringProgram
            .name(UPDATED_NAME)
            .frequency(UPDATED_FREQUENCY)
            .endDate(UPDATED_END_DATE)
            .locationText(UPDATED_LOCATION_TEXT)
            .autoCreateBooking(UPDATED_AUTO_CREATE_BOOKING)
            .nextRunDate(UPDATED_NEXT_RUN_DATE)
            .notes(UPDATED_NOTES)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);

        restRecurringProgramMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRecurringProgram.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRecurringProgram))
            )
            .andExpect(status().isOk());

        // Validate the RecurringProgram in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRecurringProgramUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedRecurringProgram, recurringProgram),
            getPersistedRecurringProgram(recurringProgram)
        );
    }

    @Test
    @Transactional
    void fullUpdateRecurringProgramWithPatch() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the recurringProgram using partial update
        RecurringProgram partialUpdatedRecurringProgram = new RecurringProgram();
        partialUpdatedRecurringProgram.setId(recurringProgram.getId());

        partialUpdatedRecurringProgram
            .name(UPDATED_NAME)
            .category(UPDATED_CATEGORY)
            .frequency(UPDATED_FREQUENCY)
            .startDate(UPDATED_START_DATE)
            .endDate(UPDATED_END_DATE)
            .startTime(UPDATED_START_TIME)
            .endTime(UPDATED_END_TIME)
            .locationText(UPDATED_LOCATION_TEXT)
            .autoCreateBooking(UPDATED_AUTO_CREATE_BOOKING)
            .nextRunDate(UPDATED_NEXT_RUN_DATE)
            .active(UPDATED_ACTIVE)
            .notes(UPDATED_NOTES)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);

        restRecurringProgramMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRecurringProgram.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRecurringProgram))
            )
            .andExpect(status().isOk());

        // Validate the RecurringProgram in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRecurringProgramUpdatableFieldsEquals(
            partialUpdatedRecurringProgram,
            getPersistedRecurringProgram(partialUpdatedRecurringProgram)
        );
    }

    @Test
    @Transactional
    void patchNonExistingRecurringProgram() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        recurringProgram.setId(longCount.incrementAndGet());

        // Create the RecurringProgram
        RecurringProgramDTO recurringProgramDTO = recurringProgramMapper.toDto(recurringProgram);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRecurringProgramMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, recurringProgramDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(recurringProgramDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecurringProgram in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRecurringProgram() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        recurringProgram.setId(longCount.incrementAndGet());

        // Create the RecurringProgram
        RecurringProgramDTO recurringProgramDTO = recurringProgramMapper.toDto(recurringProgram);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecurringProgramMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(recurringProgramDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RecurringProgram in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRecurringProgram() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        recurringProgram.setId(longCount.incrementAndGet());

        // Create the RecurringProgram
        RecurringProgramDTO recurringProgramDTO = recurringProgramMapper.toDto(recurringProgram);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRecurringProgramMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(recurringProgramDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RecurringProgram in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRecurringProgram() throws Exception {
        // Initialize the database
        insertedRecurringProgram = recurringProgramRepository.saveAndFlush(recurringProgram);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the recurringProgram
        restRecurringProgramMockMvc
            .perform(delete(ENTITY_API_URL_ID, recurringProgram.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return recurringProgramRepository.count();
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

    protected RecurringProgram getPersistedRecurringProgram(RecurringProgram recurringProgram) {
        return recurringProgramRepository.findById(recurringProgram.getId()).orElseThrow();
    }

    protected void assertPersistedRecurringProgramToMatchAllProperties(RecurringProgram expectedRecurringProgram) {
        assertRecurringProgramAllPropertiesEquals(expectedRecurringProgram, getPersistedRecurringProgram(expectedRecurringProgram));
    }

    protected void assertPersistedRecurringProgramToMatchUpdatableProperties(RecurringProgram expectedRecurringProgram) {
        assertRecurringProgramAllUpdatablePropertiesEquals(
            expectedRecurringProgram,
            getPersistedRecurringProgram(expectedRecurringProgram)
        );
    }
}
