package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.VolunteerDutyAsserts.*;
import static org.gnsg.v1.web.rest.TestUtil.createUpdateProxyForBean;
import static org.gnsg.v1.web.rest.TestUtil.sameInstant;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.gnsg.v1.IntegrationTest;
import org.gnsg.v1.domain.AnandKarajBooking;
import org.gnsg.v1.domain.Booking;
import org.gnsg.v1.domain.VolunteerDuty;
import org.gnsg.v1.domain.enumeration.VolunteerStatus;
import org.gnsg.v1.repository.VolunteerDutyRepository;
import org.gnsg.v1.service.VolunteerDutyService;
import org.gnsg.v1.service.dto.VolunteerDutyDTO;
import org.gnsg.v1.service.mapper.VolunteerDutyMapper;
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
 * Integration tests for the {@link VolunteerDutyResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class VolunteerDutyResourceIT {

    private static final LocalDate DEFAULT_DUTY_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DUTY_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_DUTY_DATE = LocalDate.ofEpochDay(-1L);

    private static final ZonedDateTime DEFAULT_START_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_START_TIME = ZonedDateTime.now(ZoneId.systemDefault()).withNano(0);
    private static final ZonedDateTime SMALLER_START_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_END_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_END_TIME = ZonedDateTime.now(ZoneId.systemDefault()).withNano(0);
    private static final ZonedDateTime SMALLER_END_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_VOLUNTEER_NAME = "AAAAAAAAAA";
    private static final String UPDATED_VOLUNTEER_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_PHONE = "AAAAAAAAAA";
    private static final String UPDATED_PHONE = "BBBBBBBBBB";

    private static final String DEFAULT_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_EMAIL = "BBBBBBBBBB";

    private static final String DEFAULT_DUTY_NAME = "AAAAAAAAAA";
    private static final String UPDATED_DUTY_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_DUTY_AREA = "AAAAAAAAAA";
    private static final String UPDATED_DUTY_AREA = "BBBBBBBBBB";

    private static final VolunteerStatus DEFAULT_STATUS = VolunteerStatus.ASSIGNED;
    private static final VolunteerStatus UPDATED_STATUS = VolunteerStatus.CONFIRMED;

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/volunteer-duties";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private VolunteerDutyRepository volunteerDutyRepository;

    @Mock
    private VolunteerDutyRepository volunteerDutyRepositoryMock;

    @Autowired
    private VolunteerDutyMapper volunteerDutyMapper;

    @Mock
    private VolunteerDutyService volunteerDutyServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restVolunteerDutyMockMvc;

    private VolunteerDuty volunteerDuty;

    private VolunteerDuty insertedVolunteerDuty;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static VolunteerDuty createEntity() {
        return new VolunteerDuty()
            .dutyDate(DEFAULT_DUTY_DATE)
            .startTime(DEFAULT_START_TIME)
            .endTime(DEFAULT_END_TIME)
            .volunteerName(DEFAULT_VOLUNTEER_NAME)
            .phone(DEFAULT_PHONE)
            .email(DEFAULT_EMAIL)
            .dutyName(DEFAULT_DUTY_NAME)
            .dutyArea(DEFAULT_DUTY_AREA)
            .status(DEFAULT_STATUS)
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
    public static VolunteerDuty createUpdatedEntity() {
        return new VolunteerDuty()
            .dutyDate(UPDATED_DUTY_DATE)
            .startTime(UPDATED_START_TIME)
            .endTime(UPDATED_END_TIME)
            .volunteerName(UPDATED_VOLUNTEER_NAME)
            .phone(UPDATED_PHONE)
            .email(UPDATED_EMAIL)
            .dutyName(UPDATED_DUTY_NAME)
            .dutyArea(UPDATED_DUTY_AREA)
            .status(UPDATED_STATUS)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
    }

    @BeforeEach
    void initTest() {
        volunteerDuty = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedVolunteerDuty != null) {
            volunteerDutyRepository.delete(insertedVolunteerDuty);
            insertedVolunteerDuty = null;
        }
    }

    @Test
    @Transactional
    void createVolunteerDuty() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the VolunteerDuty
        VolunteerDutyDTO volunteerDutyDTO = volunteerDutyMapper.toDto(volunteerDuty);
        var returnedVolunteerDutyDTO = om.readValue(
            restVolunteerDutyMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(volunteerDutyDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            VolunteerDutyDTO.class
        );

        // Validate the VolunteerDuty in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedVolunteerDuty = volunteerDutyMapper.toEntity(returnedVolunteerDutyDTO);
        assertVolunteerDutyUpdatableFieldsEquals(returnedVolunteerDuty, getPersistedVolunteerDuty(returnedVolunteerDuty));

        insertedVolunteerDuty = returnedVolunteerDuty;
    }

    @Test
    @Transactional
    void createVolunteerDutyWithExistingId() throws Exception {
        // Create the VolunteerDuty with an existing ID
        volunteerDuty.setId(1L);
        VolunteerDutyDTO volunteerDutyDTO = volunteerDutyMapper.toDto(volunteerDuty);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restVolunteerDutyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(volunteerDutyDTO)))
            .andExpect(status().isBadRequest());

        // Validate the VolunteerDuty in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDutyDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        volunteerDuty.setDutyDate(null);

        // Create the VolunteerDuty, which fails.
        VolunteerDutyDTO volunteerDutyDTO = volunteerDutyMapper.toDto(volunteerDuty);

        restVolunteerDutyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(volunteerDutyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkVolunteerNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        volunteerDuty.setVolunteerName(null);

        // Create the VolunteerDuty, which fails.
        VolunteerDutyDTO volunteerDutyDTO = volunteerDutyMapper.toDto(volunteerDuty);

        restVolunteerDutyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(volunteerDutyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDutyNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        volunteerDuty.setDutyName(null);

        // Create the VolunteerDuty, which fails.
        VolunteerDutyDTO volunteerDutyDTO = volunteerDutyMapper.toDto(volunteerDuty);

        restVolunteerDutyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(volunteerDutyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        volunteerDuty.setStatus(null);

        // Create the VolunteerDuty, which fails.
        VolunteerDutyDTO volunteerDutyDTO = volunteerDutyMapper.toDto(volunteerDuty);

        restVolunteerDutyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(volunteerDutyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllVolunteerDuties() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList
        restVolunteerDutyMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(volunteerDuty.getId().intValue())))
            .andExpect(jsonPath("$.[*].dutyDate").value(hasItem(DEFAULT_DUTY_DATE.toString())))
            .andExpect(jsonPath("$.[*].startTime").value(hasItem(sameInstant(DEFAULT_START_TIME))))
            .andExpect(jsonPath("$.[*].endTime").value(hasItem(sameInstant(DEFAULT_END_TIME))))
            .andExpect(jsonPath("$.[*].volunteerName").value(hasItem(DEFAULT_VOLUNTEER_NAME)))
            .andExpect(jsonPath("$.[*].phone").value(hasItem(DEFAULT_PHONE)))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].dutyName").value(hasItem(DEFAULT_DUTY_NAME)))
            .andExpect(jsonPath("$.[*].dutyArea").value(hasItem(DEFAULT_DUTY_AREA)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllVolunteerDutiesWithEagerRelationshipsIsEnabled() throws Exception {
        when(volunteerDutyServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restVolunteerDutyMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(volunteerDutyServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllVolunteerDutiesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(volunteerDutyServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restVolunteerDutyMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(volunteerDutyRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getVolunteerDuty() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get the volunteerDuty
        restVolunteerDutyMockMvc
            .perform(get(ENTITY_API_URL_ID, volunteerDuty.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(volunteerDuty.getId().intValue()))
            .andExpect(jsonPath("$.dutyDate").value(DEFAULT_DUTY_DATE.toString()))
            .andExpect(jsonPath("$.startTime").value(sameInstant(DEFAULT_START_TIME)))
            .andExpect(jsonPath("$.endTime").value(sameInstant(DEFAULT_END_TIME)))
            .andExpect(jsonPath("$.volunteerName").value(DEFAULT_VOLUNTEER_NAME))
            .andExpect(jsonPath("$.phone").value(DEFAULT_PHONE))
            .andExpect(jsonPath("$.email").value(DEFAULT_EMAIL))
            .andExpect(jsonPath("$.dutyName").value(DEFAULT_DUTY_NAME))
            .andExpect(jsonPath("$.dutyArea").value(DEFAULT_DUTY_AREA))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY));
    }

    @Test
    @Transactional
    void getVolunteerDutiesByIdFiltering() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        Long id = volunteerDuty.getId();

        defaultVolunteerDutyFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultVolunteerDutyFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultVolunteerDutyFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyDate equals to
        defaultVolunteerDutyFiltering("dutyDate.equals=" + DEFAULT_DUTY_DATE, "dutyDate.equals=" + UPDATED_DUTY_DATE);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyDate in
        defaultVolunteerDutyFiltering("dutyDate.in=" + DEFAULT_DUTY_DATE + "," + UPDATED_DUTY_DATE, "dutyDate.in=" + UPDATED_DUTY_DATE);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyDate is not null
        defaultVolunteerDutyFiltering("dutyDate.specified=true", "dutyDate.specified=false");
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyDate is greater than or equal to
        defaultVolunteerDutyFiltering(
            "dutyDate.greaterThanOrEqual=" + DEFAULT_DUTY_DATE,
            "dutyDate.greaterThanOrEqual=" + UPDATED_DUTY_DATE
        );
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyDate is less than or equal to
        defaultVolunteerDutyFiltering("dutyDate.lessThanOrEqual=" + DEFAULT_DUTY_DATE, "dutyDate.lessThanOrEqual=" + SMALLER_DUTY_DATE);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyDate is less than
        defaultVolunteerDutyFiltering("dutyDate.lessThan=" + UPDATED_DUTY_DATE, "dutyDate.lessThan=" + DEFAULT_DUTY_DATE);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyDate is greater than
        defaultVolunteerDutyFiltering("dutyDate.greaterThan=" + SMALLER_DUTY_DATE, "dutyDate.greaterThan=" + DEFAULT_DUTY_DATE);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByStartTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where startTime equals to
        defaultVolunteerDutyFiltering("startTime.equals=" + DEFAULT_START_TIME, "startTime.equals=" + UPDATED_START_TIME);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByStartTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where startTime in
        defaultVolunteerDutyFiltering(
            "startTime.in=" + DEFAULT_START_TIME + "," + UPDATED_START_TIME,
            "startTime.in=" + UPDATED_START_TIME
        );
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByStartTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where startTime is not null
        defaultVolunteerDutyFiltering("startTime.specified=true", "startTime.specified=false");
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByStartTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where startTime is greater than or equal to
        defaultVolunteerDutyFiltering(
            "startTime.greaterThanOrEqual=" + DEFAULT_START_TIME,
            "startTime.greaterThanOrEqual=" + UPDATED_START_TIME
        );
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByStartTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where startTime is less than or equal to
        defaultVolunteerDutyFiltering("startTime.lessThanOrEqual=" + DEFAULT_START_TIME, "startTime.lessThanOrEqual=" + SMALLER_START_TIME);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByStartTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where startTime is less than
        defaultVolunteerDutyFiltering("startTime.lessThan=" + UPDATED_START_TIME, "startTime.lessThan=" + DEFAULT_START_TIME);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByStartTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where startTime is greater than
        defaultVolunteerDutyFiltering("startTime.greaterThan=" + SMALLER_START_TIME, "startTime.greaterThan=" + DEFAULT_START_TIME);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByEndTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where endTime equals to
        defaultVolunteerDutyFiltering("endTime.equals=" + DEFAULT_END_TIME, "endTime.equals=" + UPDATED_END_TIME);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByEndTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where endTime in
        defaultVolunteerDutyFiltering("endTime.in=" + DEFAULT_END_TIME + "," + UPDATED_END_TIME, "endTime.in=" + UPDATED_END_TIME);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByEndTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where endTime is not null
        defaultVolunteerDutyFiltering("endTime.specified=true", "endTime.specified=false");
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByEndTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where endTime is greater than or equal to
        defaultVolunteerDutyFiltering("endTime.greaterThanOrEqual=" + DEFAULT_END_TIME, "endTime.greaterThanOrEqual=" + UPDATED_END_TIME);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByEndTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where endTime is less than or equal to
        defaultVolunteerDutyFiltering("endTime.lessThanOrEqual=" + DEFAULT_END_TIME, "endTime.lessThanOrEqual=" + SMALLER_END_TIME);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByEndTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where endTime is less than
        defaultVolunteerDutyFiltering("endTime.lessThan=" + UPDATED_END_TIME, "endTime.lessThan=" + DEFAULT_END_TIME);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByEndTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where endTime is greater than
        defaultVolunteerDutyFiltering("endTime.greaterThan=" + SMALLER_END_TIME, "endTime.greaterThan=" + DEFAULT_END_TIME);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByVolunteerNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where volunteerName equals to
        defaultVolunteerDutyFiltering("volunteerName.equals=" + DEFAULT_VOLUNTEER_NAME, "volunteerName.equals=" + UPDATED_VOLUNTEER_NAME);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByVolunteerNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where volunteerName in
        defaultVolunteerDutyFiltering(
            "volunteerName.in=" + DEFAULT_VOLUNTEER_NAME + "," + UPDATED_VOLUNTEER_NAME,
            "volunteerName.in=" + UPDATED_VOLUNTEER_NAME
        );
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByVolunteerNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where volunteerName is not null
        defaultVolunteerDutyFiltering("volunteerName.specified=true", "volunteerName.specified=false");
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByVolunteerNameContainsSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where volunteerName contains
        defaultVolunteerDutyFiltering(
            "volunteerName.contains=" + DEFAULT_VOLUNTEER_NAME,
            "volunteerName.contains=" + UPDATED_VOLUNTEER_NAME
        );
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByVolunteerNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where volunteerName does not contain
        defaultVolunteerDutyFiltering(
            "volunteerName.doesNotContain=" + UPDATED_VOLUNTEER_NAME,
            "volunteerName.doesNotContain=" + DEFAULT_VOLUNTEER_NAME
        );
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByPhoneIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where phone equals to
        defaultVolunteerDutyFiltering("phone.equals=" + DEFAULT_PHONE, "phone.equals=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByPhoneIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where phone in
        defaultVolunteerDutyFiltering("phone.in=" + DEFAULT_PHONE + "," + UPDATED_PHONE, "phone.in=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByPhoneIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where phone is not null
        defaultVolunteerDutyFiltering("phone.specified=true", "phone.specified=false");
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByPhoneContainsSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where phone contains
        defaultVolunteerDutyFiltering("phone.contains=" + DEFAULT_PHONE, "phone.contains=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByPhoneNotContainsSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where phone does not contain
        defaultVolunteerDutyFiltering("phone.doesNotContain=" + UPDATED_PHONE, "phone.doesNotContain=" + DEFAULT_PHONE);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByEmailIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where email equals to
        defaultVolunteerDutyFiltering("email.equals=" + DEFAULT_EMAIL, "email.equals=" + UPDATED_EMAIL);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByEmailIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where email in
        defaultVolunteerDutyFiltering("email.in=" + DEFAULT_EMAIL + "," + UPDATED_EMAIL, "email.in=" + UPDATED_EMAIL);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByEmailIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where email is not null
        defaultVolunteerDutyFiltering("email.specified=true", "email.specified=false");
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByEmailContainsSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where email contains
        defaultVolunteerDutyFiltering("email.contains=" + DEFAULT_EMAIL, "email.contains=" + UPDATED_EMAIL);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByEmailNotContainsSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where email does not contain
        defaultVolunteerDutyFiltering("email.doesNotContain=" + UPDATED_EMAIL, "email.doesNotContain=" + DEFAULT_EMAIL);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyName equals to
        defaultVolunteerDutyFiltering("dutyName.equals=" + DEFAULT_DUTY_NAME, "dutyName.equals=" + UPDATED_DUTY_NAME);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyName in
        defaultVolunteerDutyFiltering("dutyName.in=" + DEFAULT_DUTY_NAME + "," + UPDATED_DUTY_NAME, "dutyName.in=" + UPDATED_DUTY_NAME);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyName is not null
        defaultVolunteerDutyFiltering("dutyName.specified=true", "dutyName.specified=false");
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyNameContainsSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyName contains
        defaultVolunteerDutyFiltering("dutyName.contains=" + DEFAULT_DUTY_NAME, "dutyName.contains=" + UPDATED_DUTY_NAME);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyName does not contain
        defaultVolunteerDutyFiltering("dutyName.doesNotContain=" + UPDATED_DUTY_NAME, "dutyName.doesNotContain=" + DEFAULT_DUTY_NAME);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyAreaIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyArea equals to
        defaultVolunteerDutyFiltering("dutyArea.equals=" + DEFAULT_DUTY_AREA, "dutyArea.equals=" + UPDATED_DUTY_AREA);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyAreaIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyArea in
        defaultVolunteerDutyFiltering("dutyArea.in=" + DEFAULT_DUTY_AREA + "," + UPDATED_DUTY_AREA, "dutyArea.in=" + UPDATED_DUTY_AREA);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyAreaIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyArea is not null
        defaultVolunteerDutyFiltering("dutyArea.specified=true", "dutyArea.specified=false");
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyAreaContainsSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyArea contains
        defaultVolunteerDutyFiltering("dutyArea.contains=" + DEFAULT_DUTY_AREA, "dutyArea.contains=" + UPDATED_DUTY_AREA);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByDutyAreaNotContainsSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where dutyArea does not contain
        defaultVolunteerDutyFiltering("dutyArea.doesNotContain=" + UPDATED_DUTY_AREA, "dutyArea.doesNotContain=" + DEFAULT_DUTY_AREA);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where status equals to
        defaultVolunteerDutyFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where status in
        defaultVolunteerDutyFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where status is not null
        defaultVolunteerDutyFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where createdDate equals to
        defaultVolunteerDutyFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where createdDate in
        defaultVolunteerDutyFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where createdDate is not null
        defaultVolunteerDutyFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where createdBy equals to
        defaultVolunteerDutyFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where createdBy in
        defaultVolunteerDutyFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where createdBy is not null
        defaultVolunteerDutyFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where createdBy contains
        defaultVolunteerDutyFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        // Get all the volunteerDutyList where createdBy does not contain
        defaultVolunteerDutyFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByBookingIsEqualToSomething() throws Exception {
        Booking booking;
        if (TestUtil.findAll(em, Booking.class).isEmpty()) {
            volunteerDutyRepository.saveAndFlush(volunteerDuty);
            booking = BookingResourceIT.createEntity();
        } else {
            booking = TestUtil.findAll(em, Booking.class).get(0);
        }
        em.persist(booking);
        em.flush();
        volunteerDuty.setBooking(booking);
        volunteerDutyRepository.saveAndFlush(volunteerDuty);
        Long bookingId = booking.getId();
        // Get all the volunteerDutyList where booking equals to bookingId
        defaultVolunteerDutyShouldBeFound("bookingId.equals=" + bookingId);

        // Get all the volunteerDutyList where booking equals to (bookingId + 1)
        defaultVolunteerDutyShouldNotBeFound("bookingId.equals=" + (bookingId + 1));
    }

    @Test
    @Transactional
    void getAllVolunteerDutiesByAnandKarajBookingIsEqualToSomething() throws Exception {
        AnandKarajBooking anandKarajBooking;
        if (TestUtil.findAll(em, AnandKarajBooking.class).isEmpty()) {
            volunteerDutyRepository.saveAndFlush(volunteerDuty);
            anandKarajBooking = AnandKarajBookingResourceIT.createEntity();
        } else {
            anandKarajBooking = TestUtil.findAll(em, AnandKarajBooking.class).get(0);
        }
        em.persist(anandKarajBooking);
        em.flush();
        volunteerDuty.setAnandKarajBooking(anandKarajBooking);
        volunteerDutyRepository.saveAndFlush(volunteerDuty);
        Long anandKarajBookingId = anandKarajBooking.getId();
        // Get all the volunteerDutyList where anandKarajBooking equals to anandKarajBookingId
        defaultVolunteerDutyShouldBeFound("anandKarajBookingId.equals=" + anandKarajBookingId);

        // Get all the volunteerDutyList where anandKarajBooking equals to (anandKarajBookingId + 1)
        defaultVolunteerDutyShouldNotBeFound("anandKarajBookingId.equals=" + (anandKarajBookingId + 1));
    }

    private void defaultVolunteerDutyFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultVolunteerDutyShouldBeFound(shouldBeFound);
        defaultVolunteerDutyShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultVolunteerDutyShouldBeFound(String filter) throws Exception {
        restVolunteerDutyMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(volunteerDuty.getId().intValue())))
            .andExpect(jsonPath("$.[*].dutyDate").value(hasItem(DEFAULT_DUTY_DATE.toString())))
            .andExpect(jsonPath("$.[*].startTime").value(hasItem(sameInstant(DEFAULT_START_TIME))))
            .andExpect(jsonPath("$.[*].endTime").value(hasItem(sameInstant(DEFAULT_END_TIME))))
            .andExpect(jsonPath("$.[*].volunteerName").value(hasItem(DEFAULT_VOLUNTEER_NAME)))
            .andExpect(jsonPath("$.[*].phone").value(hasItem(DEFAULT_PHONE)))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].dutyName").value(hasItem(DEFAULT_DUTY_NAME)))
            .andExpect(jsonPath("$.[*].dutyArea").value(hasItem(DEFAULT_DUTY_AREA)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));

        // Check, that the count call also returns 1
        restVolunteerDutyMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultVolunteerDutyShouldNotBeFound(String filter) throws Exception {
        restVolunteerDutyMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restVolunteerDutyMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingVolunteerDuty() throws Exception {
        // Get the volunteerDuty
        restVolunteerDutyMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingVolunteerDuty() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the volunteerDuty
        VolunteerDuty updatedVolunteerDuty = volunteerDutyRepository.findById(volunteerDuty.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedVolunteerDuty are not directly saved in db
        em.detach(updatedVolunteerDuty);
        updatedVolunteerDuty
            .dutyDate(UPDATED_DUTY_DATE)
            .startTime(UPDATED_START_TIME)
            .endTime(UPDATED_END_TIME)
            .volunteerName(UPDATED_VOLUNTEER_NAME)
            .phone(UPDATED_PHONE)
            .email(UPDATED_EMAIL)
            .dutyName(UPDATED_DUTY_NAME)
            .dutyArea(UPDATED_DUTY_AREA)
            .status(UPDATED_STATUS)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
        VolunteerDutyDTO volunteerDutyDTO = volunteerDutyMapper.toDto(updatedVolunteerDuty);

        restVolunteerDutyMockMvc
            .perform(
                put(ENTITY_API_URL_ID, volunteerDutyDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(volunteerDutyDTO))
            )
            .andExpect(status().isOk());

        // Validate the VolunteerDuty in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedVolunteerDutyToMatchAllProperties(updatedVolunteerDuty);
    }

    @Test
    @Transactional
    void putNonExistingVolunteerDuty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        volunteerDuty.setId(longCount.incrementAndGet());

        // Create the VolunteerDuty
        VolunteerDutyDTO volunteerDutyDTO = volunteerDutyMapper.toDto(volunteerDuty);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restVolunteerDutyMockMvc
            .perform(
                put(ENTITY_API_URL_ID, volunteerDutyDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(volunteerDutyDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the VolunteerDuty in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchVolunteerDuty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        volunteerDuty.setId(longCount.incrementAndGet());

        // Create the VolunteerDuty
        VolunteerDutyDTO volunteerDutyDTO = volunteerDutyMapper.toDto(volunteerDuty);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVolunteerDutyMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(volunteerDutyDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the VolunteerDuty in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamVolunteerDuty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        volunteerDuty.setId(longCount.incrementAndGet());

        // Create the VolunteerDuty
        VolunteerDutyDTO volunteerDutyDTO = volunteerDutyMapper.toDto(volunteerDuty);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVolunteerDutyMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(volunteerDutyDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the VolunteerDuty in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateVolunteerDutyWithPatch() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the volunteerDuty using partial update
        VolunteerDuty partialUpdatedVolunteerDuty = new VolunteerDuty();
        partialUpdatedVolunteerDuty.setId(volunteerDuty.getId());

        partialUpdatedVolunteerDuty
            .startTime(UPDATED_START_TIME)
            .volunteerName(UPDATED_VOLUNTEER_NAME)
            .phone(UPDATED_PHONE)
            .email(UPDATED_EMAIL)
            .dutyArea(UPDATED_DUTY_AREA)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE);

        restVolunteerDutyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedVolunteerDuty.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedVolunteerDuty))
            )
            .andExpect(status().isOk());

        // Validate the VolunteerDuty in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertVolunteerDutyUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedVolunteerDuty, volunteerDuty),
            getPersistedVolunteerDuty(volunteerDuty)
        );
    }

    @Test
    @Transactional
    void fullUpdateVolunteerDutyWithPatch() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the volunteerDuty using partial update
        VolunteerDuty partialUpdatedVolunteerDuty = new VolunteerDuty();
        partialUpdatedVolunteerDuty.setId(volunteerDuty.getId());

        partialUpdatedVolunteerDuty
            .dutyDate(UPDATED_DUTY_DATE)
            .startTime(UPDATED_START_TIME)
            .endTime(UPDATED_END_TIME)
            .volunteerName(UPDATED_VOLUNTEER_NAME)
            .phone(UPDATED_PHONE)
            .email(UPDATED_EMAIL)
            .dutyName(UPDATED_DUTY_NAME)
            .dutyArea(UPDATED_DUTY_AREA)
            .status(UPDATED_STATUS)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);

        restVolunteerDutyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedVolunteerDuty.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedVolunteerDuty))
            )
            .andExpect(status().isOk());

        // Validate the VolunteerDuty in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertVolunteerDutyUpdatableFieldsEquals(partialUpdatedVolunteerDuty, getPersistedVolunteerDuty(partialUpdatedVolunteerDuty));
    }

    @Test
    @Transactional
    void patchNonExistingVolunteerDuty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        volunteerDuty.setId(longCount.incrementAndGet());

        // Create the VolunteerDuty
        VolunteerDutyDTO volunteerDutyDTO = volunteerDutyMapper.toDto(volunteerDuty);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restVolunteerDutyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, volunteerDutyDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(volunteerDutyDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the VolunteerDuty in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchVolunteerDuty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        volunteerDuty.setId(longCount.incrementAndGet());

        // Create the VolunteerDuty
        VolunteerDutyDTO volunteerDutyDTO = volunteerDutyMapper.toDto(volunteerDuty);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVolunteerDutyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(volunteerDutyDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the VolunteerDuty in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamVolunteerDuty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        volunteerDuty.setId(longCount.incrementAndGet());

        // Create the VolunteerDuty
        VolunteerDutyDTO volunteerDutyDTO = volunteerDutyMapper.toDto(volunteerDuty);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVolunteerDutyMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(volunteerDutyDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the VolunteerDuty in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteVolunteerDuty() throws Exception {
        // Initialize the database
        insertedVolunteerDuty = volunteerDutyRepository.saveAndFlush(volunteerDuty);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the volunteerDuty
        restVolunteerDutyMockMvc
            .perform(delete(ENTITY_API_URL_ID, volunteerDuty.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return volunteerDutyRepository.count();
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

    protected VolunteerDuty getPersistedVolunteerDuty(VolunteerDuty volunteerDuty) {
        return volunteerDutyRepository.findById(volunteerDuty.getId()).orElseThrow();
    }

    protected void assertPersistedVolunteerDutyToMatchAllProperties(VolunteerDuty expectedVolunteerDuty) {
        assertVolunteerDutyAllPropertiesEquals(expectedVolunteerDuty, getPersistedVolunteerDuty(expectedVolunteerDuty));
    }

    protected void assertPersistedVolunteerDutyToMatchUpdatableProperties(VolunteerDuty expectedVolunteerDuty) {
        assertVolunteerDutyAllUpdatablePropertiesEquals(expectedVolunteerDuty, getPersistedVolunteerDuty(expectedVolunteerDuty));
    }
}
