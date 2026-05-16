package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.CalendarViewSettingAsserts.*;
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
import org.gnsg.v1.domain.CalendarViewSetting;
import org.gnsg.v1.domain.enumeration.CalendarViewType;
import org.gnsg.v1.repository.CalendarViewSettingRepository;
import org.gnsg.v1.service.dto.CalendarViewSettingDTO;
import org.gnsg.v1.service.mapper.CalendarViewSettingMapper;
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
 * Integration tests for the {@link CalendarViewSettingResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class CalendarViewSettingResourceIT {

    private static final String DEFAULT_VIEW_NAME = "AAAAAAAAAA";
    private static final String UPDATED_VIEW_NAME = "BBBBBBBBBB";

    private static final CalendarViewType DEFAULT_VIEW_TYPE = CalendarViewType.DAY;
    private static final CalendarViewType UPDATED_VIEW_TYPE = CalendarViewType.WEEK;

    private static final Boolean DEFAULT_IS_DEFAULT = false;
    private static final Boolean UPDATED_IS_DEFAULT = true;

    private static final Boolean DEFAULT_SHOW_PROGRAM_BOOKINGS = false;
    private static final Boolean UPDATED_SHOW_PROGRAM_BOOKINGS = true;

    private static final Boolean DEFAULT_SHOW_ANAND_KARAJ_BOOKINGS = false;
    private static final Boolean UPDATED_SHOW_ANAND_KARAJ_BOOKINGS = true;

    private static final Boolean DEFAULT_SHOW_ROSTER_DUTIES = false;
    private static final Boolean UPDATED_SHOW_ROSTER_DUTIES = true;

    private static final Boolean DEFAULT_SHOW_VOLUNTEER_DUTIES = false;
    private static final Boolean UPDATED_SHOW_VOLUNTEER_DUTIES = true;

    private static final Boolean DEFAULT_SHOW_PALKI_DISPATCH = false;
    private static final Boolean UPDATED_SHOW_PALKI_DISPATCH = true;

    private static final Boolean DEFAULT_SHOW_CANCELLED_EVENTS = false;
    private static final Boolean UPDATED_SHOW_CANCELLED_EVENTS = true;

    private static final Integer DEFAULT_DEFAULT_START_HOUR = 0;
    private static final Integer UPDATED_DEFAULT_START_HOUR = 1;
    private static final Integer SMALLER_DEFAULT_START_HOUR = 0 - 1;

    private static final Integer DEFAULT_DEFAULT_END_HOUR = 0;
    private static final Integer UPDATED_DEFAULT_END_HOUR = 1;
    private static final Integer SMALLER_DEFAULT_END_HOUR = 0 - 1;

    private static final Integer DEFAULT_SLOT_DURATION_MINUTES = 5;
    private static final Integer UPDATED_SLOT_DURATION_MINUTES = 6;
    private static final Integer SMALLER_SLOT_DURATION_MINUTES = 5 - 1;

    private static final String DEFAULT_COLOR_PROGRAM_BOOKING = "AAAAAAAAAA";
    private static final String UPDATED_COLOR_PROGRAM_BOOKING = "BBBBBBBBBB";

    private static final String DEFAULT_COLOR_ANAND_KARAJ = "AAAAAAAAAA";
    private static final String UPDATED_COLOR_ANAND_KARAJ = "BBBBBBBBBB";

    private static final String DEFAULT_COLOR_ROSTER_DUTY = "AAAAAAAAAA";
    private static final String UPDATED_COLOR_ROSTER_DUTY = "BBBBBBBBBB";

    private static final String DEFAULT_COLOR_VOLUNTEER_DUTY = "AAAAAAAAAA";
    private static final String UPDATED_COLOR_VOLUNTEER_DUTY = "BBBBBBBBBB";

    private static final String DEFAULT_COLOR_PALKI_DISPATCH = "AAAAAAAAAA";
    private static final String UPDATED_COLOR_PALKI_DISPATCH = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/calendar-view-settings";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CalendarViewSettingRepository calendarViewSettingRepository;

    @Autowired
    private CalendarViewSettingMapper calendarViewSettingMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCalendarViewSettingMockMvc;

    private CalendarViewSetting calendarViewSetting;

    private CalendarViewSetting insertedCalendarViewSetting;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CalendarViewSetting createEntity() {
        return new CalendarViewSetting()
            .viewName(DEFAULT_VIEW_NAME)
            .viewType(DEFAULT_VIEW_TYPE)
            .isDefault(DEFAULT_IS_DEFAULT)
            .showProgramBookings(DEFAULT_SHOW_PROGRAM_BOOKINGS)
            .showAnandKarajBookings(DEFAULT_SHOW_ANAND_KARAJ_BOOKINGS)
            .showRosterDuties(DEFAULT_SHOW_ROSTER_DUTIES)
            .showVolunteerDuties(DEFAULT_SHOW_VOLUNTEER_DUTIES)
            .showPalkiDispatch(DEFAULT_SHOW_PALKI_DISPATCH)
            .showCancelledEvents(DEFAULT_SHOW_CANCELLED_EVENTS)
            .defaultStartHour(DEFAULT_DEFAULT_START_HOUR)
            .defaultEndHour(DEFAULT_DEFAULT_END_HOUR)
            .slotDurationMinutes(DEFAULT_SLOT_DURATION_MINUTES)
            .colorProgramBooking(DEFAULT_COLOR_PROGRAM_BOOKING)
            .colorAnandKaraj(DEFAULT_COLOR_ANAND_KARAJ)
            .colorRosterDuty(DEFAULT_COLOR_ROSTER_DUTY)
            .colorVolunteerDuty(DEFAULT_COLOR_VOLUNTEER_DUTY)
            .colorPalkiDispatch(DEFAULT_COLOR_PALKI_DISPATCH)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CalendarViewSetting createUpdatedEntity() {
        return new CalendarViewSetting()
            .viewName(UPDATED_VIEW_NAME)
            .viewType(UPDATED_VIEW_TYPE)
            .isDefault(UPDATED_IS_DEFAULT)
            .showProgramBookings(UPDATED_SHOW_PROGRAM_BOOKINGS)
            .showAnandKarajBookings(UPDATED_SHOW_ANAND_KARAJ_BOOKINGS)
            .showRosterDuties(UPDATED_SHOW_ROSTER_DUTIES)
            .showVolunteerDuties(UPDATED_SHOW_VOLUNTEER_DUTIES)
            .showPalkiDispatch(UPDATED_SHOW_PALKI_DISPATCH)
            .showCancelledEvents(UPDATED_SHOW_CANCELLED_EVENTS)
            .defaultStartHour(UPDATED_DEFAULT_START_HOUR)
            .defaultEndHour(UPDATED_DEFAULT_END_HOUR)
            .slotDurationMinutes(UPDATED_SLOT_DURATION_MINUTES)
            .colorProgramBooking(UPDATED_COLOR_PROGRAM_BOOKING)
            .colorAnandKaraj(UPDATED_COLOR_ANAND_KARAJ)
            .colorRosterDuty(UPDATED_COLOR_ROSTER_DUTY)
            .colorVolunteerDuty(UPDATED_COLOR_VOLUNTEER_DUTY)
            .colorPalkiDispatch(UPDATED_COLOR_PALKI_DISPATCH)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE);
    }

    @BeforeEach
    void initTest() {
        calendarViewSetting = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedCalendarViewSetting != null) {
            calendarViewSettingRepository.delete(insertedCalendarViewSetting);
            insertedCalendarViewSetting = null;
        }
    }

    @Test
    @Transactional
    void createCalendarViewSetting() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the CalendarViewSetting
        CalendarViewSettingDTO calendarViewSettingDTO = calendarViewSettingMapper.toDto(calendarViewSetting);
        var returnedCalendarViewSettingDTO = om.readValue(
            restCalendarViewSettingMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calendarViewSettingDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CalendarViewSettingDTO.class
        );

        // Validate the CalendarViewSetting in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCalendarViewSetting = calendarViewSettingMapper.toEntity(returnedCalendarViewSettingDTO);
        assertCalendarViewSettingUpdatableFieldsEquals(
            returnedCalendarViewSetting,
            getPersistedCalendarViewSetting(returnedCalendarViewSetting)
        );

        insertedCalendarViewSetting = returnedCalendarViewSetting;
    }

    @Test
    @Transactional
    void createCalendarViewSettingWithExistingId() throws Exception {
        // Create the CalendarViewSetting with an existing ID
        calendarViewSetting.setId(1L);
        CalendarViewSettingDTO calendarViewSettingDTO = calendarViewSettingMapper.toDto(calendarViewSetting);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCalendarViewSettingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calendarViewSettingDTO)))
            .andExpect(status().isBadRequest());

        // Validate the CalendarViewSetting in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkViewNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        calendarViewSetting.setViewName(null);

        // Create the CalendarViewSetting, which fails.
        CalendarViewSettingDTO calendarViewSettingDTO = calendarViewSettingMapper.toDto(calendarViewSetting);

        restCalendarViewSettingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calendarViewSettingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkViewTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        calendarViewSetting.setViewType(null);

        // Create the CalendarViewSetting, which fails.
        CalendarViewSettingDTO calendarViewSettingDTO = calendarViewSettingMapper.toDto(calendarViewSetting);

        restCalendarViewSettingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calendarViewSettingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllCalendarViewSettings() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList
        restCalendarViewSettingMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(calendarViewSetting.getId().intValue())))
            .andExpect(jsonPath("$.[*].viewName").value(hasItem(DEFAULT_VIEW_NAME)))
            .andExpect(jsonPath("$.[*].viewType").value(hasItem(DEFAULT_VIEW_TYPE.toString())))
            .andExpect(jsonPath("$.[*].isDefault").value(hasItem(DEFAULT_IS_DEFAULT)))
            .andExpect(jsonPath("$.[*].showProgramBookings").value(hasItem(DEFAULT_SHOW_PROGRAM_BOOKINGS)))
            .andExpect(jsonPath("$.[*].showAnandKarajBookings").value(hasItem(DEFAULT_SHOW_ANAND_KARAJ_BOOKINGS)))
            .andExpect(jsonPath("$.[*].showRosterDuties").value(hasItem(DEFAULT_SHOW_ROSTER_DUTIES)))
            .andExpect(jsonPath("$.[*].showVolunteerDuties").value(hasItem(DEFAULT_SHOW_VOLUNTEER_DUTIES)))
            .andExpect(jsonPath("$.[*].showPalkiDispatch").value(hasItem(DEFAULT_SHOW_PALKI_DISPATCH)))
            .andExpect(jsonPath("$.[*].showCancelledEvents").value(hasItem(DEFAULT_SHOW_CANCELLED_EVENTS)))
            .andExpect(jsonPath("$.[*].defaultStartHour").value(hasItem(DEFAULT_DEFAULT_START_HOUR)))
            .andExpect(jsonPath("$.[*].defaultEndHour").value(hasItem(DEFAULT_DEFAULT_END_HOUR)))
            .andExpect(jsonPath("$.[*].slotDurationMinutes").value(hasItem(DEFAULT_SLOT_DURATION_MINUTES)))
            .andExpect(jsonPath("$.[*].colorProgramBooking").value(hasItem(DEFAULT_COLOR_PROGRAM_BOOKING)))
            .andExpect(jsonPath("$.[*].colorAnandKaraj").value(hasItem(DEFAULT_COLOR_ANAND_KARAJ)))
            .andExpect(jsonPath("$.[*].colorRosterDuty").value(hasItem(DEFAULT_COLOR_ROSTER_DUTY)))
            .andExpect(jsonPath("$.[*].colorVolunteerDuty").value(hasItem(DEFAULT_COLOR_VOLUNTEER_DUTY)))
            .andExpect(jsonPath("$.[*].colorPalkiDispatch").value(hasItem(DEFAULT_COLOR_PALKI_DISPATCH)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())));
    }

    @Test
    @Transactional
    void getCalendarViewSetting() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get the calendarViewSetting
        restCalendarViewSettingMockMvc
            .perform(get(ENTITY_API_URL_ID, calendarViewSetting.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(calendarViewSetting.getId().intValue()))
            .andExpect(jsonPath("$.viewName").value(DEFAULT_VIEW_NAME))
            .andExpect(jsonPath("$.viewType").value(DEFAULT_VIEW_TYPE.toString()))
            .andExpect(jsonPath("$.isDefault").value(DEFAULT_IS_DEFAULT))
            .andExpect(jsonPath("$.showProgramBookings").value(DEFAULT_SHOW_PROGRAM_BOOKINGS))
            .andExpect(jsonPath("$.showAnandKarajBookings").value(DEFAULT_SHOW_ANAND_KARAJ_BOOKINGS))
            .andExpect(jsonPath("$.showRosterDuties").value(DEFAULT_SHOW_ROSTER_DUTIES))
            .andExpect(jsonPath("$.showVolunteerDuties").value(DEFAULT_SHOW_VOLUNTEER_DUTIES))
            .andExpect(jsonPath("$.showPalkiDispatch").value(DEFAULT_SHOW_PALKI_DISPATCH))
            .andExpect(jsonPath("$.showCancelledEvents").value(DEFAULT_SHOW_CANCELLED_EVENTS))
            .andExpect(jsonPath("$.defaultStartHour").value(DEFAULT_DEFAULT_START_HOUR))
            .andExpect(jsonPath("$.defaultEndHour").value(DEFAULT_DEFAULT_END_HOUR))
            .andExpect(jsonPath("$.slotDurationMinutes").value(DEFAULT_SLOT_DURATION_MINUTES))
            .andExpect(jsonPath("$.colorProgramBooking").value(DEFAULT_COLOR_PROGRAM_BOOKING))
            .andExpect(jsonPath("$.colorAnandKaraj").value(DEFAULT_COLOR_ANAND_KARAJ))
            .andExpect(jsonPath("$.colorRosterDuty").value(DEFAULT_COLOR_ROSTER_DUTY))
            .andExpect(jsonPath("$.colorVolunteerDuty").value(DEFAULT_COLOR_VOLUNTEER_DUTY))
            .andExpect(jsonPath("$.colorPalkiDispatch").value(DEFAULT_COLOR_PALKI_DISPATCH))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()));
    }

    @Test
    @Transactional
    void getCalendarViewSettingsByIdFiltering() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        Long id = calendarViewSetting.getId();

        defaultCalendarViewSettingFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultCalendarViewSettingFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultCalendarViewSettingFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByViewNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where viewName equals to
        defaultCalendarViewSettingFiltering("viewName.equals=" + DEFAULT_VIEW_NAME, "viewName.equals=" + UPDATED_VIEW_NAME);
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByViewNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where viewName in
        defaultCalendarViewSettingFiltering(
            "viewName.in=" + DEFAULT_VIEW_NAME + "," + UPDATED_VIEW_NAME,
            "viewName.in=" + UPDATED_VIEW_NAME
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByViewNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where viewName is not null
        defaultCalendarViewSettingFiltering("viewName.specified=true", "viewName.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByViewNameContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where viewName contains
        defaultCalendarViewSettingFiltering("viewName.contains=" + DEFAULT_VIEW_NAME, "viewName.contains=" + UPDATED_VIEW_NAME);
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByViewNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where viewName does not contain
        defaultCalendarViewSettingFiltering("viewName.doesNotContain=" + UPDATED_VIEW_NAME, "viewName.doesNotContain=" + DEFAULT_VIEW_NAME);
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByViewTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where viewType equals to
        defaultCalendarViewSettingFiltering("viewType.equals=" + DEFAULT_VIEW_TYPE, "viewType.equals=" + UPDATED_VIEW_TYPE);
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByViewTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where viewType in
        defaultCalendarViewSettingFiltering(
            "viewType.in=" + DEFAULT_VIEW_TYPE + "," + UPDATED_VIEW_TYPE,
            "viewType.in=" + UPDATED_VIEW_TYPE
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByViewTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where viewType is not null
        defaultCalendarViewSettingFiltering("viewType.specified=true", "viewType.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByIsDefaultIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where isDefault equals to
        defaultCalendarViewSettingFiltering("isDefault.equals=" + DEFAULT_IS_DEFAULT, "isDefault.equals=" + UPDATED_IS_DEFAULT);
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByIsDefaultIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where isDefault in
        defaultCalendarViewSettingFiltering(
            "isDefault.in=" + DEFAULT_IS_DEFAULT + "," + UPDATED_IS_DEFAULT,
            "isDefault.in=" + UPDATED_IS_DEFAULT
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByIsDefaultIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where isDefault is not null
        defaultCalendarViewSettingFiltering("isDefault.specified=true", "isDefault.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowProgramBookingsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showProgramBookings equals to
        defaultCalendarViewSettingFiltering(
            "showProgramBookings.equals=" + DEFAULT_SHOW_PROGRAM_BOOKINGS,
            "showProgramBookings.equals=" + UPDATED_SHOW_PROGRAM_BOOKINGS
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowProgramBookingsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showProgramBookings in
        defaultCalendarViewSettingFiltering(
            "showProgramBookings.in=" + DEFAULT_SHOW_PROGRAM_BOOKINGS + "," + UPDATED_SHOW_PROGRAM_BOOKINGS,
            "showProgramBookings.in=" + UPDATED_SHOW_PROGRAM_BOOKINGS
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowProgramBookingsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showProgramBookings is not null
        defaultCalendarViewSettingFiltering("showProgramBookings.specified=true", "showProgramBookings.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowAnandKarajBookingsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showAnandKarajBookings equals to
        defaultCalendarViewSettingFiltering(
            "showAnandKarajBookings.equals=" + DEFAULT_SHOW_ANAND_KARAJ_BOOKINGS,
            "showAnandKarajBookings.equals=" + UPDATED_SHOW_ANAND_KARAJ_BOOKINGS
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowAnandKarajBookingsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showAnandKarajBookings in
        defaultCalendarViewSettingFiltering(
            "showAnandKarajBookings.in=" + DEFAULT_SHOW_ANAND_KARAJ_BOOKINGS + "," + UPDATED_SHOW_ANAND_KARAJ_BOOKINGS,
            "showAnandKarajBookings.in=" + UPDATED_SHOW_ANAND_KARAJ_BOOKINGS
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowAnandKarajBookingsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showAnandKarajBookings is not null
        defaultCalendarViewSettingFiltering("showAnandKarajBookings.specified=true", "showAnandKarajBookings.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowRosterDutiesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showRosterDuties equals to
        defaultCalendarViewSettingFiltering(
            "showRosterDuties.equals=" + DEFAULT_SHOW_ROSTER_DUTIES,
            "showRosterDuties.equals=" + UPDATED_SHOW_ROSTER_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowRosterDutiesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showRosterDuties in
        defaultCalendarViewSettingFiltering(
            "showRosterDuties.in=" + DEFAULT_SHOW_ROSTER_DUTIES + "," + UPDATED_SHOW_ROSTER_DUTIES,
            "showRosterDuties.in=" + UPDATED_SHOW_ROSTER_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowRosterDutiesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showRosterDuties is not null
        defaultCalendarViewSettingFiltering("showRosterDuties.specified=true", "showRosterDuties.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowVolunteerDutiesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showVolunteerDuties equals to
        defaultCalendarViewSettingFiltering(
            "showVolunteerDuties.equals=" + DEFAULT_SHOW_VOLUNTEER_DUTIES,
            "showVolunteerDuties.equals=" + UPDATED_SHOW_VOLUNTEER_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowVolunteerDutiesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showVolunteerDuties in
        defaultCalendarViewSettingFiltering(
            "showVolunteerDuties.in=" + DEFAULT_SHOW_VOLUNTEER_DUTIES + "," + UPDATED_SHOW_VOLUNTEER_DUTIES,
            "showVolunteerDuties.in=" + UPDATED_SHOW_VOLUNTEER_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowVolunteerDutiesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showVolunteerDuties is not null
        defaultCalendarViewSettingFiltering("showVolunteerDuties.specified=true", "showVolunteerDuties.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowPalkiDispatchIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showPalkiDispatch equals to
        defaultCalendarViewSettingFiltering(
            "showPalkiDispatch.equals=" + DEFAULT_SHOW_PALKI_DISPATCH,
            "showPalkiDispatch.equals=" + UPDATED_SHOW_PALKI_DISPATCH
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowPalkiDispatchIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showPalkiDispatch in
        defaultCalendarViewSettingFiltering(
            "showPalkiDispatch.in=" + DEFAULT_SHOW_PALKI_DISPATCH + "," + UPDATED_SHOW_PALKI_DISPATCH,
            "showPalkiDispatch.in=" + UPDATED_SHOW_PALKI_DISPATCH
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowPalkiDispatchIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showPalkiDispatch is not null
        defaultCalendarViewSettingFiltering("showPalkiDispatch.specified=true", "showPalkiDispatch.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowCancelledEventsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showCancelledEvents equals to
        defaultCalendarViewSettingFiltering(
            "showCancelledEvents.equals=" + DEFAULT_SHOW_CANCELLED_EVENTS,
            "showCancelledEvents.equals=" + UPDATED_SHOW_CANCELLED_EVENTS
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowCancelledEventsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showCancelledEvents in
        defaultCalendarViewSettingFiltering(
            "showCancelledEvents.in=" + DEFAULT_SHOW_CANCELLED_EVENTS + "," + UPDATED_SHOW_CANCELLED_EVENTS,
            "showCancelledEvents.in=" + UPDATED_SHOW_CANCELLED_EVENTS
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByShowCancelledEventsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where showCancelledEvents is not null
        defaultCalendarViewSettingFiltering("showCancelledEvents.specified=true", "showCancelledEvents.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByDefaultStartHourIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where defaultStartHour equals to
        defaultCalendarViewSettingFiltering(
            "defaultStartHour.equals=" + DEFAULT_DEFAULT_START_HOUR,
            "defaultStartHour.equals=" + UPDATED_DEFAULT_START_HOUR
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByDefaultStartHourIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where defaultStartHour in
        defaultCalendarViewSettingFiltering(
            "defaultStartHour.in=" + DEFAULT_DEFAULT_START_HOUR + "," + UPDATED_DEFAULT_START_HOUR,
            "defaultStartHour.in=" + UPDATED_DEFAULT_START_HOUR
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByDefaultStartHourIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where defaultStartHour is not null
        defaultCalendarViewSettingFiltering("defaultStartHour.specified=true", "defaultStartHour.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByDefaultStartHourIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where defaultStartHour is greater than or equal to
        defaultCalendarViewSettingFiltering(
            "defaultStartHour.greaterThanOrEqual=" + DEFAULT_DEFAULT_START_HOUR,
            "defaultStartHour.greaterThanOrEqual=" + (DEFAULT_DEFAULT_START_HOUR + 1)
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByDefaultStartHourIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where defaultStartHour is less than or equal to
        defaultCalendarViewSettingFiltering(
            "defaultStartHour.lessThanOrEqual=" + DEFAULT_DEFAULT_START_HOUR,
            "defaultStartHour.lessThanOrEqual=" + SMALLER_DEFAULT_START_HOUR
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByDefaultStartHourIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where defaultStartHour is less than
        defaultCalendarViewSettingFiltering(
            "defaultStartHour.lessThan=" + (DEFAULT_DEFAULT_START_HOUR + 1),
            "defaultStartHour.lessThan=" + DEFAULT_DEFAULT_START_HOUR
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByDefaultStartHourIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where defaultStartHour is greater than
        defaultCalendarViewSettingFiltering(
            "defaultStartHour.greaterThan=" + SMALLER_DEFAULT_START_HOUR,
            "defaultStartHour.greaterThan=" + DEFAULT_DEFAULT_START_HOUR
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByDefaultEndHourIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where defaultEndHour equals to
        defaultCalendarViewSettingFiltering(
            "defaultEndHour.equals=" + DEFAULT_DEFAULT_END_HOUR,
            "defaultEndHour.equals=" + UPDATED_DEFAULT_END_HOUR
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByDefaultEndHourIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where defaultEndHour in
        defaultCalendarViewSettingFiltering(
            "defaultEndHour.in=" + DEFAULT_DEFAULT_END_HOUR + "," + UPDATED_DEFAULT_END_HOUR,
            "defaultEndHour.in=" + UPDATED_DEFAULT_END_HOUR
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByDefaultEndHourIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where defaultEndHour is not null
        defaultCalendarViewSettingFiltering("defaultEndHour.specified=true", "defaultEndHour.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByDefaultEndHourIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where defaultEndHour is greater than or equal to
        defaultCalendarViewSettingFiltering(
            "defaultEndHour.greaterThanOrEqual=" + DEFAULT_DEFAULT_END_HOUR,
            "defaultEndHour.greaterThanOrEqual=" + (DEFAULT_DEFAULT_END_HOUR + 1)
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByDefaultEndHourIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where defaultEndHour is less than or equal to
        defaultCalendarViewSettingFiltering(
            "defaultEndHour.lessThanOrEqual=" + DEFAULT_DEFAULT_END_HOUR,
            "defaultEndHour.lessThanOrEqual=" + SMALLER_DEFAULT_END_HOUR
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByDefaultEndHourIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where defaultEndHour is less than
        defaultCalendarViewSettingFiltering(
            "defaultEndHour.lessThan=" + (DEFAULT_DEFAULT_END_HOUR + 1),
            "defaultEndHour.lessThan=" + DEFAULT_DEFAULT_END_HOUR
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByDefaultEndHourIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where defaultEndHour is greater than
        defaultCalendarViewSettingFiltering(
            "defaultEndHour.greaterThan=" + SMALLER_DEFAULT_END_HOUR,
            "defaultEndHour.greaterThan=" + DEFAULT_DEFAULT_END_HOUR
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsBySlotDurationMinutesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where slotDurationMinutes equals to
        defaultCalendarViewSettingFiltering(
            "slotDurationMinutes.equals=" + DEFAULT_SLOT_DURATION_MINUTES,
            "slotDurationMinutes.equals=" + UPDATED_SLOT_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsBySlotDurationMinutesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where slotDurationMinutes in
        defaultCalendarViewSettingFiltering(
            "slotDurationMinutes.in=" + DEFAULT_SLOT_DURATION_MINUTES + "," + UPDATED_SLOT_DURATION_MINUTES,
            "slotDurationMinutes.in=" + UPDATED_SLOT_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsBySlotDurationMinutesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where slotDurationMinutes is not null
        defaultCalendarViewSettingFiltering("slotDurationMinutes.specified=true", "slotDurationMinutes.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsBySlotDurationMinutesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where slotDurationMinutes is greater than or equal to
        defaultCalendarViewSettingFiltering(
            "slotDurationMinutes.greaterThanOrEqual=" + DEFAULT_SLOT_DURATION_MINUTES,
            "slotDurationMinutes.greaterThanOrEqual=" + UPDATED_SLOT_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsBySlotDurationMinutesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where slotDurationMinutes is less than or equal to
        defaultCalendarViewSettingFiltering(
            "slotDurationMinutes.lessThanOrEqual=" + DEFAULT_SLOT_DURATION_MINUTES,
            "slotDurationMinutes.lessThanOrEqual=" + SMALLER_SLOT_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsBySlotDurationMinutesIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where slotDurationMinutes is less than
        defaultCalendarViewSettingFiltering(
            "slotDurationMinutes.lessThan=" + UPDATED_SLOT_DURATION_MINUTES,
            "slotDurationMinutes.lessThan=" + DEFAULT_SLOT_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsBySlotDurationMinutesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where slotDurationMinutes is greater than
        defaultCalendarViewSettingFiltering(
            "slotDurationMinutes.greaterThan=" + SMALLER_SLOT_DURATION_MINUTES,
            "slotDurationMinutes.greaterThan=" + DEFAULT_SLOT_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorProgramBookingIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorProgramBooking equals to
        defaultCalendarViewSettingFiltering(
            "colorProgramBooking.equals=" + DEFAULT_COLOR_PROGRAM_BOOKING,
            "colorProgramBooking.equals=" + UPDATED_COLOR_PROGRAM_BOOKING
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorProgramBookingIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorProgramBooking in
        defaultCalendarViewSettingFiltering(
            "colorProgramBooking.in=" + DEFAULT_COLOR_PROGRAM_BOOKING + "," + UPDATED_COLOR_PROGRAM_BOOKING,
            "colorProgramBooking.in=" + UPDATED_COLOR_PROGRAM_BOOKING
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorProgramBookingIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorProgramBooking is not null
        defaultCalendarViewSettingFiltering("colorProgramBooking.specified=true", "colorProgramBooking.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorProgramBookingContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorProgramBooking contains
        defaultCalendarViewSettingFiltering(
            "colorProgramBooking.contains=" + DEFAULT_COLOR_PROGRAM_BOOKING,
            "colorProgramBooking.contains=" + UPDATED_COLOR_PROGRAM_BOOKING
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorProgramBookingNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorProgramBooking does not contain
        defaultCalendarViewSettingFiltering(
            "colorProgramBooking.doesNotContain=" + UPDATED_COLOR_PROGRAM_BOOKING,
            "colorProgramBooking.doesNotContain=" + DEFAULT_COLOR_PROGRAM_BOOKING
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorAnandKarajIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorAnandKaraj equals to
        defaultCalendarViewSettingFiltering(
            "colorAnandKaraj.equals=" + DEFAULT_COLOR_ANAND_KARAJ,
            "colorAnandKaraj.equals=" + UPDATED_COLOR_ANAND_KARAJ
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorAnandKarajIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorAnandKaraj in
        defaultCalendarViewSettingFiltering(
            "colorAnandKaraj.in=" + DEFAULT_COLOR_ANAND_KARAJ + "," + UPDATED_COLOR_ANAND_KARAJ,
            "colorAnandKaraj.in=" + UPDATED_COLOR_ANAND_KARAJ
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorAnandKarajIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorAnandKaraj is not null
        defaultCalendarViewSettingFiltering("colorAnandKaraj.specified=true", "colorAnandKaraj.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorAnandKarajContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorAnandKaraj contains
        defaultCalendarViewSettingFiltering(
            "colorAnandKaraj.contains=" + DEFAULT_COLOR_ANAND_KARAJ,
            "colorAnandKaraj.contains=" + UPDATED_COLOR_ANAND_KARAJ
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorAnandKarajNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorAnandKaraj does not contain
        defaultCalendarViewSettingFiltering(
            "colorAnandKaraj.doesNotContain=" + UPDATED_COLOR_ANAND_KARAJ,
            "colorAnandKaraj.doesNotContain=" + DEFAULT_COLOR_ANAND_KARAJ
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorRosterDutyIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorRosterDuty equals to
        defaultCalendarViewSettingFiltering(
            "colorRosterDuty.equals=" + DEFAULT_COLOR_ROSTER_DUTY,
            "colorRosterDuty.equals=" + UPDATED_COLOR_ROSTER_DUTY
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorRosterDutyIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorRosterDuty in
        defaultCalendarViewSettingFiltering(
            "colorRosterDuty.in=" + DEFAULT_COLOR_ROSTER_DUTY + "," + UPDATED_COLOR_ROSTER_DUTY,
            "colorRosterDuty.in=" + UPDATED_COLOR_ROSTER_DUTY
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorRosterDutyIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorRosterDuty is not null
        defaultCalendarViewSettingFiltering("colorRosterDuty.specified=true", "colorRosterDuty.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorRosterDutyContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorRosterDuty contains
        defaultCalendarViewSettingFiltering(
            "colorRosterDuty.contains=" + DEFAULT_COLOR_ROSTER_DUTY,
            "colorRosterDuty.contains=" + UPDATED_COLOR_ROSTER_DUTY
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorRosterDutyNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorRosterDuty does not contain
        defaultCalendarViewSettingFiltering(
            "colorRosterDuty.doesNotContain=" + UPDATED_COLOR_ROSTER_DUTY,
            "colorRosterDuty.doesNotContain=" + DEFAULT_COLOR_ROSTER_DUTY
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorVolunteerDutyIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorVolunteerDuty equals to
        defaultCalendarViewSettingFiltering(
            "colorVolunteerDuty.equals=" + DEFAULT_COLOR_VOLUNTEER_DUTY,
            "colorVolunteerDuty.equals=" + UPDATED_COLOR_VOLUNTEER_DUTY
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorVolunteerDutyIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorVolunteerDuty in
        defaultCalendarViewSettingFiltering(
            "colorVolunteerDuty.in=" + DEFAULT_COLOR_VOLUNTEER_DUTY + "," + UPDATED_COLOR_VOLUNTEER_DUTY,
            "colorVolunteerDuty.in=" + UPDATED_COLOR_VOLUNTEER_DUTY
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorVolunteerDutyIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorVolunteerDuty is not null
        defaultCalendarViewSettingFiltering("colorVolunteerDuty.specified=true", "colorVolunteerDuty.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorVolunteerDutyContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorVolunteerDuty contains
        defaultCalendarViewSettingFiltering(
            "colorVolunteerDuty.contains=" + DEFAULT_COLOR_VOLUNTEER_DUTY,
            "colorVolunteerDuty.contains=" + UPDATED_COLOR_VOLUNTEER_DUTY
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorVolunteerDutyNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorVolunteerDuty does not contain
        defaultCalendarViewSettingFiltering(
            "colorVolunteerDuty.doesNotContain=" + UPDATED_COLOR_VOLUNTEER_DUTY,
            "colorVolunteerDuty.doesNotContain=" + DEFAULT_COLOR_VOLUNTEER_DUTY
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorPalkiDispatchIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorPalkiDispatch equals to
        defaultCalendarViewSettingFiltering(
            "colorPalkiDispatch.equals=" + DEFAULT_COLOR_PALKI_DISPATCH,
            "colorPalkiDispatch.equals=" + UPDATED_COLOR_PALKI_DISPATCH
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorPalkiDispatchIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorPalkiDispatch in
        defaultCalendarViewSettingFiltering(
            "colorPalkiDispatch.in=" + DEFAULT_COLOR_PALKI_DISPATCH + "," + UPDATED_COLOR_PALKI_DISPATCH,
            "colorPalkiDispatch.in=" + UPDATED_COLOR_PALKI_DISPATCH
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorPalkiDispatchIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorPalkiDispatch is not null
        defaultCalendarViewSettingFiltering("colorPalkiDispatch.specified=true", "colorPalkiDispatch.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorPalkiDispatchContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorPalkiDispatch contains
        defaultCalendarViewSettingFiltering(
            "colorPalkiDispatch.contains=" + DEFAULT_COLOR_PALKI_DISPATCH,
            "colorPalkiDispatch.contains=" + UPDATED_COLOR_PALKI_DISPATCH
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByColorPalkiDispatchNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where colorPalkiDispatch does not contain
        defaultCalendarViewSettingFiltering(
            "colorPalkiDispatch.doesNotContain=" + UPDATED_COLOR_PALKI_DISPATCH,
            "colorPalkiDispatch.doesNotContain=" + DEFAULT_COLOR_PALKI_DISPATCH
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where createdBy equals to
        defaultCalendarViewSettingFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where createdBy in
        defaultCalendarViewSettingFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where createdBy is not null
        defaultCalendarViewSettingFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where createdBy contains
        defaultCalendarViewSettingFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where createdBy does not contain
        defaultCalendarViewSettingFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where createdDate equals to
        defaultCalendarViewSettingFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where createdDate in
        defaultCalendarViewSettingFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllCalendarViewSettingsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        // Get all the calendarViewSettingList where createdDate is not null
        defaultCalendarViewSettingFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    private void defaultCalendarViewSettingFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultCalendarViewSettingShouldBeFound(shouldBeFound);
        defaultCalendarViewSettingShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultCalendarViewSettingShouldBeFound(String filter) throws Exception {
        restCalendarViewSettingMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(calendarViewSetting.getId().intValue())))
            .andExpect(jsonPath("$.[*].viewName").value(hasItem(DEFAULT_VIEW_NAME)))
            .andExpect(jsonPath("$.[*].viewType").value(hasItem(DEFAULT_VIEW_TYPE.toString())))
            .andExpect(jsonPath("$.[*].isDefault").value(hasItem(DEFAULT_IS_DEFAULT)))
            .andExpect(jsonPath("$.[*].showProgramBookings").value(hasItem(DEFAULT_SHOW_PROGRAM_BOOKINGS)))
            .andExpect(jsonPath("$.[*].showAnandKarajBookings").value(hasItem(DEFAULT_SHOW_ANAND_KARAJ_BOOKINGS)))
            .andExpect(jsonPath("$.[*].showRosterDuties").value(hasItem(DEFAULT_SHOW_ROSTER_DUTIES)))
            .andExpect(jsonPath("$.[*].showVolunteerDuties").value(hasItem(DEFAULT_SHOW_VOLUNTEER_DUTIES)))
            .andExpect(jsonPath("$.[*].showPalkiDispatch").value(hasItem(DEFAULT_SHOW_PALKI_DISPATCH)))
            .andExpect(jsonPath("$.[*].showCancelledEvents").value(hasItem(DEFAULT_SHOW_CANCELLED_EVENTS)))
            .andExpect(jsonPath("$.[*].defaultStartHour").value(hasItem(DEFAULT_DEFAULT_START_HOUR)))
            .andExpect(jsonPath("$.[*].defaultEndHour").value(hasItem(DEFAULT_DEFAULT_END_HOUR)))
            .andExpect(jsonPath("$.[*].slotDurationMinutes").value(hasItem(DEFAULT_SLOT_DURATION_MINUTES)))
            .andExpect(jsonPath("$.[*].colorProgramBooking").value(hasItem(DEFAULT_COLOR_PROGRAM_BOOKING)))
            .andExpect(jsonPath("$.[*].colorAnandKaraj").value(hasItem(DEFAULT_COLOR_ANAND_KARAJ)))
            .andExpect(jsonPath("$.[*].colorRosterDuty").value(hasItem(DEFAULT_COLOR_ROSTER_DUTY)))
            .andExpect(jsonPath("$.[*].colorVolunteerDuty").value(hasItem(DEFAULT_COLOR_VOLUNTEER_DUTY)))
            .andExpect(jsonPath("$.[*].colorPalkiDispatch").value(hasItem(DEFAULT_COLOR_PALKI_DISPATCH)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())));

        // Check, that the count call also returns 1
        restCalendarViewSettingMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultCalendarViewSettingShouldNotBeFound(String filter) throws Exception {
        restCalendarViewSettingMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restCalendarViewSettingMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingCalendarViewSetting() throws Exception {
        // Get the calendarViewSetting
        restCalendarViewSettingMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCalendarViewSetting() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the calendarViewSetting
        CalendarViewSetting updatedCalendarViewSetting = calendarViewSettingRepository.findById(calendarViewSetting.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCalendarViewSetting are not directly saved in db
        em.detach(updatedCalendarViewSetting);
        updatedCalendarViewSetting
            .viewName(UPDATED_VIEW_NAME)
            .viewType(UPDATED_VIEW_TYPE)
            .isDefault(UPDATED_IS_DEFAULT)
            .showProgramBookings(UPDATED_SHOW_PROGRAM_BOOKINGS)
            .showAnandKarajBookings(UPDATED_SHOW_ANAND_KARAJ_BOOKINGS)
            .showRosterDuties(UPDATED_SHOW_ROSTER_DUTIES)
            .showVolunteerDuties(UPDATED_SHOW_VOLUNTEER_DUTIES)
            .showPalkiDispatch(UPDATED_SHOW_PALKI_DISPATCH)
            .showCancelledEvents(UPDATED_SHOW_CANCELLED_EVENTS)
            .defaultStartHour(UPDATED_DEFAULT_START_HOUR)
            .defaultEndHour(UPDATED_DEFAULT_END_HOUR)
            .slotDurationMinutes(UPDATED_SLOT_DURATION_MINUTES)
            .colorProgramBooking(UPDATED_COLOR_PROGRAM_BOOKING)
            .colorAnandKaraj(UPDATED_COLOR_ANAND_KARAJ)
            .colorRosterDuty(UPDATED_COLOR_ROSTER_DUTY)
            .colorVolunteerDuty(UPDATED_COLOR_VOLUNTEER_DUTY)
            .colorPalkiDispatch(UPDATED_COLOR_PALKI_DISPATCH)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE);
        CalendarViewSettingDTO calendarViewSettingDTO = calendarViewSettingMapper.toDto(updatedCalendarViewSetting);

        restCalendarViewSettingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, calendarViewSettingDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(calendarViewSettingDTO))
            )
            .andExpect(status().isOk());

        // Validate the CalendarViewSetting in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCalendarViewSettingToMatchAllProperties(updatedCalendarViewSetting);
    }

    @Test
    @Transactional
    void putNonExistingCalendarViewSetting() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calendarViewSetting.setId(longCount.incrementAndGet());

        // Create the CalendarViewSetting
        CalendarViewSettingDTO calendarViewSettingDTO = calendarViewSettingMapper.toDto(calendarViewSetting);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCalendarViewSettingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, calendarViewSettingDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(calendarViewSettingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CalendarViewSetting in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCalendarViewSetting() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calendarViewSetting.setId(longCount.incrementAndGet());

        // Create the CalendarViewSetting
        CalendarViewSettingDTO calendarViewSettingDTO = calendarViewSettingMapper.toDto(calendarViewSetting);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCalendarViewSettingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(calendarViewSettingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CalendarViewSetting in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCalendarViewSetting() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calendarViewSetting.setId(longCount.incrementAndGet());

        // Create the CalendarViewSetting
        CalendarViewSettingDTO calendarViewSettingDTO = calendarViewSettingMapper.toDto(calendarViewSetting);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCalendarViewSettingMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calendarViewSettingDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CalendarViewSetting in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCalendarViewSettingWithPatch() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the calendarViewSetting using partial update
        CalendarViewSetting partialUpdatedCalendarViewSetting = new CalendarViewSetting();
        partialUpdatedCalendarViewSetting.setId(calendarViewSetting.getId());

        partialUpdatedCalendarViewSetting
            .viewName(UPDATED_VIEW_NAME)
            .showProgramBookings(UPDATED_SHOW_PROGRAM_BOOKINGS)
            .showAnandKarajBookings(UPDATED_SHOW_ANAND_KARAJ_BOOKINGS)
            .showRosterDuties(UPDATED_SHOW_ROSTER_DUTIES)
            .showVolunteerDuties(UPDATED_SHOW_VOLUNTEER_DUTIES)
            .showCancelledEvents(UPDATED_SHOW_CANCELLED_EVENTS)
            .defaultStartHour(UPDATED_DEFAULT_START_HOUR)
            .defaultEndHour(UPDATED_DEFAULT_END_HOUR)
            .colorProgramBooking(UPDATED_COLOR_PROGRAM_BOOKING)
            .colorRosterDuty(UPDATED_COLOR_ROSTER_DUTY)
            .colorVolunteerDuty(UPDATED_COLOR_VOLUNTEER_DUTY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE);

        restCalendarViewSettingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCalendarViewSetting.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCalendarViewSetting))
            )
            .andExpect(status().isOk());

        // Validate the CalendarViewSetting in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCalendarViewSettingUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCalendarViewSetting, calendarViewSetting),
            getPersistedCalendarViewSetting(calendarViewSetting)
        );
    }

    @Test
    @Transactional
    void fullUpdateCalendarViewSettingWithPatch() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the calendarViewSetting using partial update
        CalendarViewSetting partialUpdatedCalendarViewSetting = new CalendarViewSetting();
        partialUpdatedCalendarViewSetting.setId(calendarViewSetting.getId());

        partialUpdatedCalendarViewSetting
            .viewName(UPDATED_VIEW_NAME)
            .viewType(UPDATED_VIEW_TYPE)
            .isDefault(UPDATED_IS_DEFAULT)
            .showProgramBookings(UPDATED_SHOW_PROGRAM_BOOKINGS)
            .showAnandKarajBookings(UPDATED_SHOW_ANAND_KARAJ_BOOKINGS)
            .showRosterDuties(UPDATED_SHOW_ROSTER_DUTIES)
            .showVolunteerDuties(UPDATED_SHOW_VOLUNTEER_DUTIES)
            .showPalkiDispatch(UPDATED_SHOW_PALKI_DISPATCH)
            .showCancelledEvents(UPDATED_SHOW_CANCELLED_EVENTS)
            .defaultStartHour(UPDATED_DEFAULT_START_HOUR)
            .defaultEndHour(UPDATED_DEFAULT_END_HOUR)
            .slotDurationMinutes(UPDATED_SLOT_DURATION_MINUTES)
            .colorProgramBooking(UPDATED_COLOR_PROGRAM_BOOKING)
            .colorAnandKaraj(UPDATED_COLOR_ANAND_KARAJ)
            .colorRosterDuty(UPDATED_COLOR_ROSTER_DUTY)
            .colorVolunteerDuty(UPDATED_COLOR_VOLUNTEER_DUTY)
            .colorPalkiDispatch(UPDATED_COLOR_PALKI_DISPATCH)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE);

        restCalendarViewSettingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCalendarViewSetting.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCalendarViewSetting))
            )
            .andExpect(status().isOk());

        // Validate the CalendarViewSetting in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCalendarViewSettingUpdatableFieldsEquals(
            partialUpdatedCalendarViewSetting,
            getPersistedCalendarViewSetting(partialUpdatedCalendarViewSetting)
        );
    }

    @Test
    @Transactional
    void patchNonExistingCalendarViewSetting() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calendarViewSetting.setId(longCount.incrementAndGet());

        // Create the CalendarViewSetting
        CalendarViewSettingDTO calendarViewSettingDTO = calendarViewSettingMapper.toDto(calendarViewSetting);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCalendarViewSettingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, calendarViewSettingDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(calendarViewSettingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CalendarViewSetting in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCalendarViewSetting() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calendarViewSetting.setId(longCount.incrementAndGet());

        // Create the CalendarViewSetting
        CalendarViewSettingDTO calendarViewSettingDTO = calendarViewSettingMapper.toDto(calendarViewSetting);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCalendarViewSettingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(calendarViewSettingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CalendarViewSetting in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCalendarViewSetting() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calendarViewSetting.setId(longCount.incrementAndGet());

        // Create the CalendarViewSetting
        CalendarViewSettingDTO calendarViewSettingDTO = calendarViewSettingMapper.toDto(calendarViewSetting);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCalendarViewSettingMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(calendarViewSettingDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the CalendarViewSetting in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCalendarViewSetting() throws Exception {
        // Initialize the database
        insertedCalendarViewSetting = calendarViewSettingRepository.saveAndFlush(calendarViewSetting);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the calendarViewSetting
        restCalendarViewSettingMockMvc
            .perform(delete(ENTITY_API_URL_ID, calendarViewSetting.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return calendarViewSettingRepository.count();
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

    protected CalendarViewSetting getPersistedCalendarViewSetting(CalendarViewSetting calendarViewSetting) {
        return calendarViewSettingRepository.findById(calendarViewSetting.getId()).orElseThrow();
    }

    protected void assertPersistedCalendarViewSettingToMatchAllProperties(CalendarViewSetting expectedCalendarViewSetting) {
        assertCalendarViewSettingAllPropertiesEquals(
            expectedCalendarViewSetting,
            getPersistedCalendarViewSetting(expectedCalendarViewSetting)
        );
    }

    protected void assertPersistedCalendarViewSettingToMatchUpdatableProperties(CalendarViewSetting expectedCalendarViewSetting) {
        assertCalendarViewSettingAllUpdatablePropertiesEquals(
            expectedCalendarViewSetting,
            getPersistedCalendarViewSetting(expectedCalendarViewSetting)
        );
    }
}
