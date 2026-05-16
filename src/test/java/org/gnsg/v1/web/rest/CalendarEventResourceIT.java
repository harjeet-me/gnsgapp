package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.CalendarEventAsserts.*;
import static org.gnsg.v1.web.rest.TestUtil.createUpdateProxyForBean;
import static org.gnsg.v1.web.rest.TestUtil.sameInstant;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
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
import org.gnsg.v1.domain.CalendarEvent;
import org.gnsg.v1.domain.RosterDuty;
import org.gnsg.v1.domain.enumeration.CalendarEventType;
import org.gnsg.v1.repository.CalendarEventRepository;
import org.gnsg.v1.service.CalendarEventService;
import org.gnsg.v1.service.dto.CalendarEventDTO;
import org.gnsg.v1.service.mapper.CalendarEventMapper;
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
 * Integration tests for the {@link CalendarEventResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class CalendarEventResourceIT {

    private static final CalendarEventType DEFAULT_EVENT_TYPE = CalendarEventType.PROGRAM_BOOKING;
    private static final CalendarEventType UPDATED_EVENT_TYPE = CalendarEventType.ANAND_KARAJ;

    private static final String DEFAULT_REFERENCE_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_REFERENCE_NO = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_NO = "BBBBBBBBBB";

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final ZonedDateTime DEFAULT_START_DATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_START_DATE_TIME = ZonedDateTime.now(ZoneId.systemDefault()).withNano(0);
    private static final ZonedDateTime SMALLER_START_DATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_END_DATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_END_DATE_TIME = ZonedDateTime.now(ZoneId.systemDefault()).withNano(0);
    private static final ZonedDateTime SMALLER_END_DATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final Boolean DEFAULT_ALL_DAY = false;
    private static final Boolean UPDATED_ALL_DAY = true;

    private static final String DEFAULT_LOCATION_TEXT = "AAAAAAAAAA";
    private static final String UPDATED_LOCATION_TEXT = "BBBBBBBBBB";

    private static final String DEFAULT_STATUS = "AAAAAAAAAA";
    private static final String UPDATED_STATUS = "BBBBBBBBBB";

    private static final String DEFAULT_COLOR_CODE = "AAAAAAAAAA";
    private static final String UPDATED_COLOR_CODE = "BBBBBBBBBB";

    private static final Integer DEFAULT_DISPLAY_ORDER = 1;
    private static final Integer UPDATED_DISPLAY_ORDER = 2;
    private static final Integer SMALLER_DISPLAY_ORDER = 1 - 1;

    private static final Boolean DEFAULT_IS_PRIVATE = false;
    private static final Boolean UPDATED_IS_PRIVATE = true;

    private static final Boolean DEFAULT_VISIBLE_TO_PUBLIC = false;
    private static final Boolean UPDATED_VISIBLE_TO_PUBLIC = true;

    private static final Boolean DEFAULT_VISIBLE_TO_GRANTHI = false;
    private static final Boolean UPDATED_VISIBLE_TO_GRANTHI = true;

    private static final String DEFAULT_EXTRA_DATA = "AAAAAAAAAA";
    private static final String UPDATED_EXTRA_DATA = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/calendar-events";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CalendarEventRepository calendarEventRepository;

    @Mock
    private CalendarEventRepository calendarEventRepositoryMock;

    @Autowired
    private CalendarEventMapper calendarEventMapper;

    @Mock
    private CalendarEventService calendarEventServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCalendarEventMockMvc;

    private CalendarEvent calendarEvent;

    private CalendarEvent insertedCalendarEvent;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CalendarEvent createEntity() {
        return new CalendarEvent()
            .eventType(DEFAULT_EVENT_TYPE)
            .referenceType(DEFAULT_REFERENCE_TYPE)
            .referenceNo(DEFAULT_REFERENCE_NO)
            .title(DEFAULT_TITLE)
            .description(DEFAULT_DESCRIPTION)
            .startDateTime(DEFAULT_START_DATE_TIME)
            .endDateTime(DEFAULT_END_DATE_TIME)
            .allDay(DEFAULT_ALL_DAY)
            .locationText(DEFAULT_LOCATION_TEXT)
            .status(DEFAULT_STATUS)
            .colorCode(DEFAULT_COLOR_CODE)
            .displayOrder(DEFAULT_DISPLAY_ORDER)
            .isPrivate(DEFAULT_IS_PRIVATE)
            .visibleToPublic(DEFAULT_VISIBLE_TO_PUBLIC)
            .visibleToGranthi(DEFAULT_VISIBLE_TO_GRANTHI)
            .extraData(DEFAULT_EXTRA_DATA)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CalendarEvent createUpdatedEntity() {
        return new CalendarEvent()
            .eventType(UPDATED_EVENT_TYPE)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .startDateTime(UPDATED_START_DATE_TIME)
            .endDateTime(UPDATED_END_DATE_TIME)
            .allDay(UPDATED_ALL_DAY)
            .locationText(UPDATED_LOCATION_TEXT)
            .status(UPDATED_STATUS)
            .colorCode(UPDATED_COLOR_CODE)
            .displayOrder(UPDATED_DISPLAY_ORDER)
            .isPrivate(UPDATED_IS_PRIVATE)
            .visibleToPublic(UPDATED_VISIBLE_TO_PUBLIC)
            .visibleToGranthi(UPDATED_VISIBLE_TO_GRANTHI)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        calendarEvent = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedCalendarEvent != null) {
            calendarEventRepository.delete(insertedCalendarEvent);
            insertedCalendarEvent = null;
        }
    }

    @Test
    @Transactional
    void createCalendarEvent() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the CalendarEvent
        CalendarEventDTO calendarEventDTO = calendarEventMapper.toDto(calendarEvent);
        var returnedCalendarEventDTO = om.readValue(
            restCalendarEventMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calendarEventDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CalendarEventDTO.class
        );

        // Validate the CalendarEvent in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCalendarEvent = calendarEventMapper.toEntity(returnedCalendarEventDTO);
        assertCalendarEventUpdatableFieldsEquals(returnedCalendarEvent, getPersistedCalendarEvent(returnedCalendarEvent));

        insertedCalendarEvent = returnedCalendarEvent;
    }

    @Test
    @Transactional
    void createCalendarEventWithExistingId() throws Exception {
        // Create the CalendarEvent with an existing ID
        calendarEvent.setId(1L);
        CalendarEventDTO calendarEventDTO = calendarEventMapper.toDto(calendarEvent);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCalendarEventMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calendarEventDTO)))
            .andExpect(status().isBadRequest());

        // Validate the CalendarEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkEventTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        calendarEvent.setEventType(null);

        // Create the CalendarEvent, which fails.
        CalendarEventDTO calendarEventDTO = calendarEventMapper.toDto(calendarEvent);

        restCalendarEventMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calendarEventDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkReferenceTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        calendarEvent.setReferenceType(null);

        // Create the CalendarEvent, which fails.
        CalendarEventDTO calendarEventDTO = calendarEventMapper.toDto(calendarEvent);

        restCalendarEventMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calendarEventDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkReferenceNoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        calendarEvent.setReferenceNo(null);

        // Create the CalendarEvent, which fails.
        CalendarEventDTO calendarEventDTO = calendarEventMapper.toDto(calendarEvent);

        restCalendarEventMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calendarEventDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTitleIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        calendarEvent.setTitle(null);

        // Create the CalendarEvent, which fails.
        CalendarEventDTO calendarEventDTO = calendarEventMapper.toDto(calendarEvent);

        restCalendarEventMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calendarEventDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStartDateTimeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        calendarEvent.setStartDateTime(null);

        // Create the CalendarEvent, which fails.
        CalendarEventDTO calendarEventDTO = calendarEventMapper.toDto(calendarEvent);

        restCalendarEventMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calendarEventDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEndDateTimeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        calendarEvent.setEndDateTime(null);

        // Create the CalendarEvent, which fails.
        CalendarEventDTO calendarEventDTO = calendarEventMapper.toDto(calendarEvent);

        restCalendarEventMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calendarEventDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllCalendarEvents() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList
        restCalendarEventMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(calendarEvent.getId().intValue())))
            .andExpect(jsonPath("$.[*].eventType").value(hasItem(DEFAULT_EVENT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].referenceType").value(hasItem(DEFAULT_REFERENCE_TYPE)))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].startDateTime").value(hasItem(sameInstant(DEFAULT_START_DATE_TIME))))
            .andExpect(jsonPath("$.[*].endDateTime").value(hasItem(sameInstant(DEFAULT_END_DATE_TIME))))
            .andExpect(jsonPath("$.[*].allDay").value(hasItem(DEFAULT_ALL_DAY)))
            .andExpect(jsonPath("$.[*].locationText").value(hasItem(DEFAULT_LOCATION_TEXT)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS)))
            .andExpect(jsonPath("$.[*].colorCode").value(hasItem(DEFAULT_COLOR_CODE)))
            .andExpect(jsonPath("$.[*].displayOrder").value(hasItem(DEFAULT_DISPLAY_ORDER)))
            .andExpect(jsonPath("$.[*].isPrivate").value(hasItem(DEFAULT_IS_PRIVATE)))
            .andExpect(jsonPath("$.[*].visibleToPublic").value(hasItem(DEFAULT_VISIBLE_TO_PUBLIC)))
            .andExpect(jsonPath("$.[*].visibleToGranthi").value(hasItem(DEFAULT_VISIBLE_TO_GRANTHI)))
            .andExpect(jsonPath("$.[*].extraData").value(hasItem(DEFAULT_EXTRA_DATA)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCalendarEventsWithEagerRelationshipsIsEnabled() throws Exception {
        when(calendarEventServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCalendarEventMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(calendarEventServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCalendarEventsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(calendarEventServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCalendarEventMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(calendarEventRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getCalendarEvent() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get the calendarEvent
        restCalendarEventMockMvc
            .perform(get(ENTITY_API_URL_ID, calendarEvent.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(calendarEvent.getId().intValue()))
            .andExpect(jsonPath("$.eventType").value(DEFAULT_EVENT_TYPE.toString()))
            .andExpect(jsonPath("$.referenceType").value(DEFAULT_REFERENCE_TYPE))
            .andExpect(jsonPath("$.referenceNo").value(DEFAULT_REFERENCE_NO))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.startDateTime").value(sameInstant(DEFAULT_START_DATE_TIME)))
            .andExpect(jsonPath("$.endDateTime").value(sameInstant(DEFAULT_END_DATE_TIME)))
            .andExpect(jsonPath("$.allDay").value(DEFAULT_ALL_DAY))
            .andExpect(jsonPath("$.locationText").value(DEFAULT_LOCATION_TEXT))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS))
            .andExpect(jsonPath("$.colorCode").value(DEFAULT_COLOR_CODE))
            .andExpect(jsonPath("$.displayOrder").value(DEFAULT_DISPLAY_ORDER))
            .andExpect(jsonPath("$.isPrivate").value(DEFAULT_IS_PRIVATE))
            .andExpect(jsonPath("$.visibleToPublic").value(DEFAULT_VISIBLE_TO_PUBLIC))
            .andExpect(jsonPath("$.visibleToGranthi").value(DEFAULT_VISIBLE_TO_GRANTHI))
            .andExpect(jsonPath("$.extraData").value(DEFAULT_EXTRA_DATA))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getCalendarEventsByIdFiltering() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        Long id = calendarEvent.getId();

        defaultCalendarEventFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultCalendarEventFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultCalendarEventFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByEventTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where eventType equals to
        defaultCalendarEventFiltering("eventType.equals=" + DEFAULT_EVENT_TYPE, "eventType.equals=" + UPDATED_EVENT_TYPE);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByEventTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where eventType in
        defaultCalendarEventFiltering(
            "eventType.in=" + DEFAULT_EVENT_TYPE + "," + UPDATED_EVENT_TYPE,
            "eventType.in=" + UPDATED_EVENT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByEventTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where eventType is not null
        defaultCalendarEventFiltering("eventType.specified=true", "eventType.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarEventsByReferenceTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where referenceType equals to
        defaultCalendarEventFiltering("referenceType.equals=" + DEFAULT_REFERENCE_TYPE, "referenceType.equals=" + UPDATED_REFERENCE_TYPE);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByReferenceTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where referenceType in
        defaultCalendarEventFiltering(
            "referenceType.in=" + DEFAULT_REFERENCE_TYPE + "," + UPDATED_REFERENCE_TYPE,
            "referenceType.in=" + UPDATED_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByReferenceTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where referenceType is not null
        defaultCalendarEventFiltering("referenceType.specified=true", "referenceType.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarEventsByReferenceTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where referenceType contains
        defaultCalendarEventFiltering(
            "referenceType.contains=" + DEFAULT_REFERENCE_TYPE,
            "referenceType.contains=" + UPDATED_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByReferenceTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where referenceType does not contain
        defaultCalendarEventFiltering(
            "referenceType.doesNotContain=" + UPDATED_REFERENCE_TYPE,
            "referenceType.doesNotContain=" + DEFAULT_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByReferenceNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where referenceNo equals to
        defaultCalendarEventFiltering("referenceNo.equals=" + DEFAULT_REFERENCE_NO, "referenceNo.equals=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByReferenceNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where referenceNo in
        defaultCalendarEventFiltering(
            "referenceNo.in=" + DEFAULT_REFERENCE_NO + "," + UPDATED_REFERENCE_NO,
            "referenceNo.in=" + UPDATED_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByReferenceNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where referenceNo is not null
        defaultCalendarEventFiltering("referenceNo.specified=true", "referenceNo.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarEventsByReferenceNoContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where referenceNo contains
        defaultCalendarEventFiltering("referenceNo.contains=" + DEFAULT_REFERENCE_NO, "referenceNo.contains=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByReferenceNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where referenceNo does not contain
        defaultCalendarEventFiltering(
            "referenceNo.doesNotContain=" + UPDATED_REFERENCE_NO,
            "referenceNo.doesNotContain=" + DEFAULT_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByTitleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where title equals to
        defaultCalendarEventFiltering("title.equals=" + DEFAULT_TITLE, "title.equals=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByTitleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where title in
        defaultCalendarEventFiltering("title.in=" + DEFAULT_TITLE + "," + UPDATED_TITLE, "title.in=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByTitleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where title is not null
        defaultCalendarEventFiltering("title.specified=true", "title.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarEventsByTitleContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where title contains
        defaultCalendarEventFiltering("title.contains=" + DEFAULT_TITLE, "title.contains=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByTitleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where title does not contain
        defaultCalendarEventFiltering("title.doesNotContain=" + UPDATED_TITLE, "title.doesNotContain=" + DEFAULT_TITLE);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByStartDateTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where startDateTime equals to
        defaultCalendarEventFiltering("startDateTime.equals=" + DEFAULT_START_DATE_TIME, "startDateTime.equals=" + UPDATED_START_DATE_TIME);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByStartDateTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where startDateTime in
        defaultCalendarEventFiltering(
            "startDateTime.in=" + DEFAULT_START_DATE_TIME + "," + UPDATED_START_DATE_TIME,
            "startDateTime.in=" + UPDATED_START_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByStartDateTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where startDateTime is not null
        defaultCalendarEventFiltering("startDateTime.specified=true", "startDateTime.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarEventsByStartDateTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where startDateTime is greater than or equal to
        defaultCalendarEventFiltering(
            "startDateTime.greaterThanOrEqual=" + DEFAULT_START_DATE_TIME,
            "startDateTime.greaterThanOrEqual=" + UPDATED_START_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByStartDateTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where startDateTime is less than or equal to
        defaultCalendarEventFiltering(
            "startDateTime.lessThanOrEqual=" + DEFAULT_START_DATE_TIME,
            "startDateTime.lessThanOrEqual=" + SMALLER_START_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByStartDateTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where startDateTime is less than
        defaultCalendarEventFiltering(
            "startDateTime.lessThan=" + UPDATED_START_DATE_TIME,
            "startDateTime.lessThan=" + DEFAULT_START_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByStartDateTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where startDateTime is greater than
        defaultCalendarEventFiltering(
            "startDateTime.greaterThan=" + SMALLER_START_DATE_TIME,
            "startDateTime.greaterThan=" + DEFAULT_START_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByEndDateTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where endDateTime equals to
        defaultCalendarEventFiltering("endDateTime.equals=" + DEFAULT_END_DATE_TIME, "endDateTime.equals=" + UPDATED_END_DATE_TIME);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByEndDateTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where endDateTime in
        defaultCalendarEventFiltering(
            "endDateTime.in=" + DEFAULT_END_DATE_TIME + "," + UPDATED_END_DATE_TIME,
            "endDateTime.in=" + UPDATED_END_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByEndDateTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where endDateTime is not null
        defaultCalendarEventFiltering("endDateTime.specified=true", "endDateTime.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarEventsByEndDateTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where endDateTime is greater than or equal to
        defaultCalendarEventFiltering(
            "endDateTime.greaterThanOrEqual=" + DEFAULT_END_DATE_TIME,
            "endDateTime.greaterThanOrEqual=" + UPDATED_END_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByEndDateTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where endDateTime is less than or equal to
        defaultCalendarEventFiltering(
            "endDateTime.lessThanOrEqual=" + DEFAULT_END_DATE_TIME,
            "endDateTime.lessThanOrEqual=" + SMALLER_END_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByEndDateTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where endDateTime is less than
        defaultCalendarEventFiltering("endDateTime.lessThan=" + UPDATED_END_DATE_TIME, "endDateTime.lessThan=" + DEFAULT_END_DATE_TIME);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByEndDateTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where endDateTime is greater than
        defaultCalendarEventFiltering(
            "endDateTime.greaterThan=" + SMALLER_END_DATE_TIME,
            "endDateTime.greaterThan=" + DEFAULT_END_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByAllDayIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where allDay equals to
        defaultCalendarEventFiltering("allDay.equals=" + DEFAULT_ALL_DAY, "allDay.equals=" + UPDATED_ALL_DAY);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByAllDayIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where allDay in
        defaultCalendarEventFiltering("allDay.in=" + DEFAULT_ALL_DAY + "," + UPDATED_ALL_DAY, "allDay.in=" + UPDATED_ALL_DAY);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByAllDayIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where allDay is not null
        defaultCalendarEventFiltering("allDay.specified=true", "allDay.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarEventsByLocationTextIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where locationText equals to
        defaultCalendarEventFiltering("locationText.equals=" + DEFAULT_LOCATION_TEXT, "locationText.equals=" + UPDATED_LOCATION_TEXT);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByLocationTextIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where locationText in
        defaultCalendarEventFiltering(
            "locationText.in=" + DEFAULT_LOCATION_TEXT + "," + UPDATED_LOCATION_TEXT,
            "locationText.in=" + UPDATED_LOCATION_TEXT
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByLocationTextIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where locationText is not null
        defaultCalendarEventFiltering("locationText.specified=true", "locationText.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarEventsByLocationTextContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where locationText contains
        defaultCalendarEventFiltering("locationText.contains=" + DEFAULT_LOCATION_TEXT, "locationText.contains=" + UPDATED_LOCATION_TEXT);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByLocationTextNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where locationText does not contain
        defaultCalendarEventFiltering(
            "locationText.doesNotContain=" + UPDATED_LOCATION_TEXT,
            "locationText.doesNotContain=" + DEFAULT_LOCATION_TEXT
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where status equals to
        defaultCalendarEventFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where status in
        defaultCalendarEventFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where status is not null
        defaultCalendarEventFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarEventsByStatusContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where status contains
        defaultCalendarEventFiltering("status.contains=" + DEFAULT_STATUS, "status.contains=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByStatusNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where status does not contain
        defaultCalendarEventFiltering("status.doesNotContain=" + UPDATED_STATUS, "status.doesNotContain=" + DEFAULT_STATUS);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByColorCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where colorCode equals to
        defaultCalendarEventFiltering("colorCode.equals=" + DEFAULT_COLOR_CODE, "colorCode.equals=" + UPDATED_COLOR_CODE);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByColorCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where colorCode in
        defaultCalendarEventFiltering(
            "colorCode.in=" + DEFAULT_COLOR_CODE + "," + UPDATED_COLOR_CODE,
            "colorCode.in=" + UPDATED_COLOR_CODE
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByColorCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where colorCode is not null
        defaultCalendarEventFiltering("colorCode.specified=true", "colorCode.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarEventsByColorCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where colorCode contains
        defaultCalendarEventFiltering("colorCode.contains=" + DEFAULT_COLOR_CODE, "colorCode.contains=" + UPDATED_COLOR_CODE);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByColorCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where colorCode does not contain
        defaultCalendarEventFiltering("colorCode.doesNotContain=" + UPDATED_COLOR_CODE, "colorCode.doesNotContain=" + DEFAULT_COLOR_CODE);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByDisplayOrderIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where displayOrder equals to
        defaultCalendarEventFiltering("displayOrder.equals=" + DEFAULT_DISPLAY_ORDER, "displayOrder.equals=" + UPDATED_DISPLAY_ORDER);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByDisplayOrderIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where displayOrder in
        defaultCalendarEventFiltering(
            "displayOrder.in=" + DEFAULT_DISPLAY_ORDER + "," + UPDATED_DISPLAY_ORDER,
            "displayOrder.in=" + UPDATED_DISPLAY_ORDER
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByDisplayOrderIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where displayOrder is not null
        defaultCalendarEventFiltering("displayOrder.specified=true", "displayOrder.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarEventsByDisplayOrderIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where displayOrder is greater than or equal to
        defaultCalendarEventFiltering(
            "displayOrder.greaterThanOrEqual=" + DEFAULT_DISPLAY_ORDER,
            "displayOrder.greaterThanOrEqual=" + UPDATED_DISPLAY_ORDER
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByDisplayOrderIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where displayOrder is less than or equal to
        defaultCalendarEventFiltering(
            "displayOrder.lessThanOrEqual=" + DEFAULT_DISPLAY_ORDER,
            "displayOrder.lessThanOrEqual=" + SMALLER_DISPLAY_ORDER
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByDisplayOrderIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where displayOrder is less than
        defaultCalendarEventFiltering("displayOrder.lessThan=" + UPDATED_DISPLAY_ORDER, "displayOrder.lessThan=" + DEFAULT_DISPLAY_ORDER);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByDisplayOrderIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where displayOrder is greater than
        defaultCalendarEventFiltering(
            "displayOrder.greaterThan=" + SMALLER_DISPLAY_ORDER,
            "displayOrder.greaterThan=" + DEFAULT_DISPLAY_ORDER
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByIsPrivateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where isPrivate equals to
        defaultCalendarEventFiltering("isPrivate.equals=" + DEFAULT_IS_PRIVATE, "isPrivate.equals=" + UPDATED_IS_PRIVATE);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByIsPrivateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where isPrivate in
        defaultCalendarEventFiltering(
            "isPrivate.in=" + DEFAULT_IS_PRIVATE + "," + UPDATED_IS_PRIVATE,
            "isPrivate.in=" + UPDATED_IS_PRIVATE
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByIsPrivateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where isPrivate is not null
        defaultCalendarEventFiltering("isPrivate.specified=true", "isPrivate.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarEventsByVisibleToPublicIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where visibleToPublic equals to
        defaultCalendarEventFiltering(
            "visibleToPublic.equals=" + DEFAULT_VISIBLE_TO_PUBLIC,
            "visibleToPublic.equals=" + UPDATED_VISIBLE_TO_PUBLIC
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByVisibleToPublicIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where visibleToPublic in
        defaultCalendarEventFiltering(
            "visibleToPublic.in=" + DEFAULT_VISIBLE_TO_PUBLIC + "," + UPDATED_VISIBLE_TO_PUBLIC,
            "visibleToPublic.in=" + UPDATED_VISIBLE_TO_PUBLIC
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByVisibleToPublicIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where visibleToPublic is not null
        defaultCalendarEventFiltering("visibleToPublic.specified=true", "visibleToPublic.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarEventsByVisibleToGranthiIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where visibleToGranthi equals to
        defaultCalendarEventFiltering(
            "visibleToGranthi.equals=" + DEFAULT_VISIBLE_TO_GRANTHI,
            "visibleToGranthi.equals=" + UPDATED_VISIBLE_TO_GRANTHI
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByVisibleToGranthiIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where visibleToGranthi in
        defaultCalendarEventFiltering(
            "visibleToGranthi.in=" + DEFAULT_VISIBLE_TO_GRANTHI + "," + UPDATED_VISIBLE_TO_GRANTHI,
            "visibleToGranthi.in=" + UPDATED_VISIBLE_TO_GRANTHI
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByVisibleToGranthiIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where visibleToGranthi is not null
        defaultCalendarEventFiltering("visibleToGranthi.specified=true", "visibleToGranthi.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarEventsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where createdDate equals to
        defaultCalendarEventFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllCalendarEventsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where createdDate in
        defaultCalendarEventFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where createdDate is not null
        defaultCalendarEventFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarEventsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where lastModifiedDate equals to
        defaultCalendarEventFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where lastModifiedDate in
        defaultCalendarEventFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllCalendarEventsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        // Get all the calendarEventList where lastModifiedDate is not null
        defaultCalendarEventFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarEventsByBookingIsEqualToSomething() throws Exception {
        Booking booking;
        if (TestUtil.findAll(em, Booking.class).isEmpty()) {
            calendarEventRepository.saveAndFlush(calendarEvent);
            booking = BookingResourceIT.createEntity();
        } else {
            booking = TestUtil.findAll(em, Booking.class).get(0);
        }
        em.persist(booking);
        em.flush();
        calendarEvent.setBooking(booking);
        calendarEventRepository.saveAndFlush(calendarEvent);
        Long bookingId = booking.getId();
        // Get all the calendarEventList where booking equals to bookingId
        defaultCalendarEventShouldBeFound("bookingId.equals=" + bookingId);

        // Get all the calendarEventList where booking equals to (bookingId + 1)
        defaultCalendarEventShouldNotBeFound("bookingId.equals=" + (bookingId + 1));
    }

    @Test
    @Transactional
    void getAllCalendarEventsByAnandKarajBookingIsEqualToSomething() throws Exception {
        AnandKarajBooking anandKarajBooking;
        if (TestUtil.findAll(em, AnandKarajBooking.class).isEmpty()) {
            calendarEventRepository.saveAndFlush(calendarEvent);
            anandKarajBooking = AnandKarajBookingResourceIT.createEntity();
        } else {
            anandKarajBooking = TestUtil.findAll(em, AnandKarajBooking.class).get(0);
        }
        em.persist(anandKarajBooking);
        em.flush();
        calendarEvent.setAnandKarajBooking(anandKarajBooking);
        calendarEventRepository.saveAndFlush(calendarEvent);
        Long anandKarajBookingId = anandKarajBooking.getId();
        // Get all the calendarEventList where anandKarajBooking equals to anandKarajBookingId
        defaultCalendarEventShouldBeFound("anandKarajBookingId.equals=" + anandKarajBookingId);

        // Get all the calendarEventList where anandKarajBooking equals to (anandKarajBookingId + 1)
        defaultCalendarEventShouldNotBeFound("anandKarajBookingId.equals=" + (anandKarajBookingId + 1));
    }

    @Test
    @Transactional
    void getAllCalendarEventsByRosterDutyIsEqualToSomething() throws Exception {
        RosterDuty rosterDuty;
        if (TestUtil.findAll(em, RosterDuty.class).isEmpty()) {
            calendarEventRepository.saveAndFlush(calendarEvent);
            rosterDuty = RosterDutyResourceIT.createEntity(em);
        } else {
            rosterDuty = TestUtil.findAll(em, RosterDuty.class).get(0);
        }
        em.persist(rosterDuty);
        em.flush();
        calendarEvent.setRosterDuty(rosterDuty);
        calendarEventRepository.saveAndFlush(calendarEvent);
        Long rosterDutyId = rosterDuty.getId();
        // Get all the calendarEventList where rosterDuty equals to rosterDutyId
        defaultCalendarEventShouldBeFound("rosterDutyId.equals=" + rosterDutyId);

        // Get all the calendarEventList where rosterDuty equals to (rosterDutyId + 1)
        defaultCalendarEventShouldNotBeFound("rosterDutyId.equals=" + (rosterDutyId + 1));
    }

    private void defaultCalendarEventFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultCalendarEventShouldBeFound(shouldBeFound);
        defaultCalendarEventShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultCalendarEventShouldBeFound(String filter) throws Exception {
        restCalendarEventMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(calendarEvent.getId().intValue())))
            .andExpect(jsonPath("$.[*].eventType").value(hasItem(DEFAULT_EVENT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].referenceType").value(hasItem(DEFAULT_REFERENCE_TYPE)))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].startDateTime").value(hasItem(sameInstant(DEFAULT_START_DATE_TIME))))
            .andExpect(jsonPath("$.[*].endDateTime").value(hasItem(sameInstant(DEFAULT_END_DATE_TIME))))
            .andExpect(jsonPath("$.[*].allDay").value(hasItem(DEFAULT_ALL_DAY)))
            .andExpect(jsonPath("$.[*].locationText").value(hasItem(DEFAULT_LOCATION_TEXT)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS)))
            .andExpect(jsonPath("$.[*].colorCode").value(hasItem(DEFAULT_COLOR_CODE)))
            .andExpect(jsonPath("$.[*].displayOrder").value(hasItem(DEFAULT_DISPLAY_ORDER)))
            .andExpect(jsonPath("$.[*].isPrivate").value(hasItem(DEFAULT_IS_PRIVATE)))
            .andExpect(jsonPath("$.[*].visibleToPublic").value(hasItem(DEFAULT_VISIBLE_TO_PUBLIC)))
            .andExpect(jsonPath("$.[*].visibleToGranthi").value(hasItem(DEFAULT_VISIBLE_TO_GRANTHI)))
            .andExpect(jsonPath("$.[*].extraData").value(hasItem(DEFAULT_EXTRA_DATA)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restCalendarEventMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultCalendarEventShouldNotBeFound(String filter) throws Exception {
        restCalendarEventMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restCalendarEventMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingCalendarEvent() throws Exception {
        // Get the calendarEvent
        restCalendarEventMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCalendarEvent() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the calendarEvent
        CalendarEvent updatedCalendarEvent = calendarEventRepository.findById(calendarEvent.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCalendarEvent are not directly saved in db
        em.detach(updatedCalendarEvent);
        updatedCalendarEvent
            .eventType(UPDATED_EVENT_TYPE)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .startDateTime(UPDATED_START_DATE_TIME)
            .endDateTime(UPDATED_END_DATE_TIME)
            .allDay(UPDATED_ALL_DAY)
            .locationText(UPDATED_LOCATION_TEXT)
            .status(UPDATED_STATUS)
            .colorCode(UPDATED_COLOR_CODE)
            .displayOrder(UPDATED_DISPLAY_ORDER)
            .isPrivate(UPDATED_IS_PRIVATE)
            .visibleToPublic(UPDATED_VISIBLE_TO_PUBLIC)
            .visibleToGranthi(UPDATED_VISIBLE_TO_GRANTHI)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        CalendarEventDTO calendarEventDTO = calendarEventMapper.toDto(updatedCalendarEvent);

        restCalendarEventMockMvc
            .perform(
                put(ENTITY_API_URL_ID, calendarEventDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(calendarEventDTO))
            )
            .andExpect(status().isOk());

        // Validate the CalendarEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCalendarEventToMatchAllProperties(updatedCalendarEvent);
    }

    @Test
    @Transactional
    void putNonExistingCalendarEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calendarEvent.setId(longCount.incrementAndGet());

        // Create the CalendarEvent
        CalendarEventDTO calendarEventDTO = calendarEventMapper.toDto(calendarEvent);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCalendarEventMockMvc
            .perform(
                put(ENTITY_API_URL_ID, calendarEventDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(calendarEventDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CalendarEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCalendarEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calendarEvent.setId(longCount.incrementAndGet());

        // Create the CalendarEvent
        CalendarEventDTO calendarEventDTO = calendarEventMapper.toDto(calendarEvent);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCalendarEventMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(calendarEventDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CalendarEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCalendarEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calendarEvent.setId(longCount.incrementAndGet());

        // Create the CalendarEvent
        CalendarEventDTO calendarEventDTO = calendarEventMapper.toDto(calendarEvent);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCalendarEventMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calendarEventDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CalendarEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCalendarEventWithPatch() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the calendarEvent using partial update
        CalendarEvent partialUpdatedCalendarEvent = new CalendarEvent();
        partialUpdatedCalendarEvent.setId(calendarEvent.getId());

        partialUpdatedCalendarEvent
            .eventType(UPDATED_EVENT_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .description(UPDATED_DESCRIPTION)
            .startDateTime(UPDATED_START_DATE_TIME)
            .allDay(UPDATED_ALL_DAY)
            .displayOrder(UPDATED_DISPLAY_ORDER)
            .isPrivate(UPDATED_IS_PRIVATE)
            .visibleToGranthi(UPDATED_VISIBLE_TO_GRANTHI)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restCalendarEventMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCalendarEvent.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCalendarEvent))
            )
            .andExpect(status().isOk());

        // Validate the CalendarEvent in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCalendarEventUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCalendarEvent, calendarEvent),
            getPersistedCalendarEvent(calendarEvent)
        );
    }

    @Test
    @Transactional
    void fullUpdateCalendarEventWithPatch() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the calendarEvent using partial update
        CalendarEvent partialUpdatedCalendarEvent = new CalendarEvent();
        partialUpdatedCalendarEvent.setId(calendarEvent.getId());

        partialUpdatedCalendarEvent
            .eventType(UPDATED_EVENT_TYPE)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .startDateTime(UPDATED_START_DATE_TIME)
            .endDateTime(UPDATED_END_DATE_TIME)
            .allDay(UPDATED_ALL_DAY)
            .locationText(UPDATED_LOCATION_TEXT)
            .status(UPDATED_STATUS)
            .colorCode(UPDATED_COLOR_CODE)
            .displayOrder(UPDATED_DISPLAY_ORDER)
            .isPrivate(UPDATED_IS_PRIVATE)
            .visibleToPublic(UPDATED_VISIBLE_TO_PUBLIC)
            .visibleToGranthi(UPDATED_VISIBLE_TO_GRANTHI)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restCalendarEventMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCalendarEvent.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCalendarEvent))
            )
            .andExpect(status().isOk());

        // Validate the CalendarEvent in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCalendarEventUpdatableFieldsEquals(partialUpdatedCalendarEvent, getPersistedCalendarEvent(partialUpdatedCalendarEvent));
    }

    @Test
    @Transactional
    void patchNonExistingCalendarEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calendarEvent.setId(longCount.incrementAndGet());

        // Create the CalendarEvent
        CalendarEventDTO calendarEventDTO = calendarEventMapper.toDto(calendarEvent);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCalendarEventMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, calendarEventDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(calendarEventDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CalendarEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCalendarEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calendarEvent.setId(longCount.incrementAndGet());

        // Create the CalendarEvent
        CalendarEventDTO calendarEventDTO = calendarEventMapper.toDto(calendarEvent);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCalendarEventMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(calendarEventDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CalendarEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCalendarEvent() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calendarEvent.setId(longCount.incrementAndGet());

        // Create the CalendarEvent
        CalendarEventDTO calendarEventDTO = calendarEventMapper.toDto(calendarEvent);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCalendarEventMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(calendarEventDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CalendarEvent in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCalendarEvent() throws Exception {
        // Initialize the database
        insertedCalendarEvent = calendarEventRepository.saveAndFlush(calendarEvent);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the calendarEvent
        restCalendarEventMockMvc
            .perform(delete(ENTITY_API_URL_ID, calendarEvent.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return calendarEventRepository.count();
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

    protected CalendarEvent getPersistedCalendarEvent(CalendarEvent calendarEvent) {
        return calendarEventRepository.findById(calendarEvent.getId()).orElseThrow();
    }

    protected void assertPersistedCalendarEventToMatchAllProperties(CalendarEvent expectedCalendarEvent) {
        assertCalendarEventAllPropertiesEquals(expectedCalendarEvent, getPersistedCalendarEvent(expectedCalendarEvent));
    }

    protected void assertPersistedCalendarEventToMatchUpdatableProperties(CalendarEvent expectedCalendarEvent) {
        assertCalendarEventAllUpdatablePropertiesEquals(expectedCalendarEvent, getPersistedCalendarEvent(expectedCalendarEvent));
    }
}
