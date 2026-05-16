package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.RosterDutyAsserts.*;
import static org.gnsg.v1.web.rest.TestUtil.createUpdateProxyForBean;
import static org.gnsg.v1.web.rest.TestUtil.sameInstant;
import static org.gnsg.v1.web.rest.TestUtil.sameNumber;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
import org.gnsg.v1.domain.GranthiSingh;
import org.gnsg.v1.domain.RosterDuty;
import org.gnsg.v1.domain.enumeration.AttendanceStatus;
import org.gnsg.v1.domain.enumeration.BookingCategory;
import org.gnsg.v1.domain.enumeration.DutyStatus;
import org.gnsg.v1.repository.RosterDutyRepository;
import org.gnsg.v1.service.RosterDutyService;
import org.gnsg.v1.service.dto.RosterDutyDTO;
import org.gnsg.v1.service.mapper.RosterDutyMapper;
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
 * Integration tests for the {@link RosterDutyResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class RosterDutyResourceIT {

    private static final LocalDate DEFAULT_DUTY_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DUTY_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_DUTY_DATE = LocalDate.ofEpochDay(-1L);

    private static final ZonedDateTime DEFAULT_START_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_START_TIME = ZonedDateTime.now(ZoneId.systemDefault()).withNano(0);
    private static final ZonedDateTime SMALLER_START_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_END_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_END_TIME = ZonedDateTime.now(ZoneId.systemDefault()).withNano(0);
    private static final ZonedDateTime SMALLER_END_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_DUTY_NAME = "AAAAAAAAAA";
    private static final String UPDATED_DUTY_NAME = "BBBBBBBBBB";

    private static final BookingCategory DEFAULT_DUTY_CATEGORY = BookingCategory.AKHAND_PATH;
    private static final BookingCategory UPDATED_DUTY_CATEGORY = BookingCategory.SEHAJ_PATH;

    private static final String DEFAULT_LOCATION_TEXT = "AAAAAAAAAA";
    private static final String UPDATED_LOCATION_TEXT = "BBBBBBBBBB";

    private static final DutyStatus DEFAULT_STATUS = DutyStatus.DRAFT;
    private static final DutyStatus UPDATED_STATUS = DutyStatus.ASSIGNED;

    private static final AttendanceStatus DEFAULT_ATTENDANCE_STATUS = AttendanceStatus.NOT_MARKED;
    private static final AttendanceStatus UPDATED_ATTENDANCE_STATUS = AttendanceStatus.PRESENT;

    private static final Instant DEFAULT_ASSIGNED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_ASSIGNED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_RESPONDED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_RESPONDED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_DECLINE_REASON = "AAAAAAAAAA";
    private static final String UPDATED_DECLINE_REASON = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_RATE_AMOUNT = new BigDecimal(0);
    private static final BigDecimal UPDATED_RATE_AMOUNT = new BigDecimal(1);
    private static final BigDecimal SMALLER_RATE_AMOUNT = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_CALCULATED_AMOUNT = new BigDecimal(0);
    private static final BigDecimal UPDATED_CALCULATED_AMOUNT = new BigDecimal(1);
    private static final BigDecimal SMALLER_CALCULATED_AMOUNT = new BigDecimal(0 - 1);

    private static final Boolean DEFAULT_PAYMENT_ELIGIBLE = false;
    private static final Boolean UPDATED_PAYMENT_ELIGIBLE = true;

    private static final Boolean DEFAULT_PAYMENT_GENERATED = false;
    private static final Boolean UPDATED_PAYMENT_GENERATED = true;

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final String DEFAULT_COMPLETION_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_COMPLETION_NOTES = "BBBBBBBBBB";

    private static final String DEFAULT_EXTRA_DATA = "AAAAAAAAAA";
    private static final String UPDATED_EXTRA_DATA = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ARCHIVED = false;
    private static final Boolean UPDATED_ARCHIVED = true;

    private static final String ENTITY_API_URL = "/api/roster-duties";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private RosterDutyRepository rosterDutyRepository;

    @Mock
    private RosterDutyRepository rosterDutyRepositoryMock;

    @Autowired
    private RosterDutyMapper rosterDutyMapper;

    @Mock
    private RosterDutyService rosterDutyServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRosterDutyMockMvc;

    private RosterDuty rosterDuty;

    private RosterDuty insertedRosterDuty;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RosterDuty createEntity(EntityManager em) {
        RosterDuty rosterDuty = new RosterDuty()
            .dutyDate(DEFAULT_DUTY_DATE)
            .startTime(DEFAULT_START_TIME)
            .endTime(DEFAULT_END_TIME)
            .dutyName(DEFAULT_DUTY_NAME)
            .dutyCategory(DEFAULT_DUTY_CATEGORY)
            .locationText(DEFAULT_LOCATION_TEXT)
            .status(DEFAULT_STATUS)
            .attendanceStatus(DEFAULT_ATTENDANCE_STATUS)
            .assignedAt(DEFAULT_ASSIGNED_AT)
            .respondedAt(DEFAULT_RESPONDED_AT)
            .declineReason(DEFAULT_DECLINE_REASON)
            .rateAmount(DEFAULT_RATE_AMOUNT)
            .calculatedAmount(DEFAULT_CALCULATED_AMOUNT)
            .paymentEligible(DEFAULT_PAYMENT_ELIGIBLE)
            .paymentGenerated(DEFAULT_PAYMENT_GENERATED)
            .notes(DEFAULT_NOTES)
            .completionNotes(DEFAULT_COMPLETION_NOTES)
            .extraData(DEFAULT_EXTRA_DATA)
            .createdDate(DEFAULT_CREATED_DATE)
            .createdBy(DEFAULT_CREATED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .archived(DEFAULT_ARCHIVED);
        // Add required entity
        GranthiSingh granthiSingh;
        if (TestUtil.findAll(em, GranthiSingh.class).isEmpty()) {
            granthiSingh = GranthiSinghResourceIT.createEntity();
            em.persist(granthiSingh);
            em.flush();
        } else {
            granthiSingh = TestUtil.findAll(em, GranthiSingh.class).get(0);
        }
        rosterDuty.setAssignedGranthi(granthiSingh);
        return rosterDuty;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RosterDuty createUpdatedEntity(EntityManager em) {
        RosterDuty updatedRosterDuty = new RosterDuty()
            .dutyDate(UPDATED_DUTY_DATE)
            .startTime(UPDATED_START_TIME)
            .endTime(UPDATED_END_TIME)
            .dutyName(UPDATED_DUTY_NAME)
            .dutyCategory(UPDATED_DUTY_CATEGORY)
            .locationText(UPDATED_LOCATION_TEXT)
            .status(UPDATED_STATUS)
            .attendanceStatus(UPDATED_ATTENDANCE_STATUS)
            .assignedAt(UPDATED_ASSIGNED_AT)
            .respondedAt(UPDATED_RESPONDED_AT)
            .declineReason(UPDATED_DECLINE_REASON)
            .rateAmount(UPDATED_RATE_AMOUNT)
            .calculatedAmount(UPDATED_CALCULATED_AMOUNT)
            .paymentEligible(UPDATED_PAYMENT_ELIGIBLE)
            .paymentGenerated(UPDATED_PAYMENT_GENERATED)
            .notes(UPDATED_NOTES)
            .completionNotes(UPDATED_COMPLETION_NOTES)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .archived(UPDATED_ARCHIVED);
        // Add required entity
        GranthiSingh granthiSingh;
        if (TestUtil.findAll(em, GranthiSingh.class).isEmpty()) {
            granthiSingh = GranthiSinghResourceIT.createUpdatedEntity();
            em.persist(granthiSingh);
            em.flush();
        } else {
            granthiSingh = TestUtil.findAll(em, GranthiSingh.class).get(0);
        }
        updatedRosterDuty.setAssignedGranthi(granthiSingh);
        return updatedRosterDuty;
    }

    @BeforeEach
    void initTest() {
        rosterDuty = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedRosterDuty != null) {
            rosterDutyRepository.delete(insertedRosterDuty);
            insertedRosterDuty = null;
        }
    }

    @Test
    @Transactional
    void createRosterDuty() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the RosterDuty
        RosterDutyDTO rosterDutyDTO = rosterDutyMapper.toDto(rosterDuty);
        var returnedRosterDutyDTO = om.readValue(
            restRosterDutyMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rosterDutyDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            RosterDutyDTO.class
        );

        // Validate the RosterDuty in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedRosterDuty = rosterDutyMapper.toEntity(returnedRosterDutyDTO);
        assertRosterDutyUpdatableFieldsEquals(returnedRosterDuty, getPersistedRosterDuty(returnedRosterDuty));

        insertedRosterDuty = returnedRosterDuty;
    }

    @Test
    @Transactional
    void createRosterDutyWithExistingId() throws Exception {
        // Create the RosterDuty with an existing ID
        rosterDuty.setId(1L);
        RosterDutyDTO rosterDutyDTO = rosterDutyMapper.toDto(rosterDuty);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restRosterDutyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rosterDutyDTO)))
            .andExpect(status().isBadRequest());

        // Validate the RosterDuty in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDutyDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rosterDuty.setDutyDate(null);

        // Create the RosterDuty, which fails.
        RosterDutyDTO rosterDutyDTO = rosterDutyMapper.toDto(rosterDuty);

        restRosterDutyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rosterDutyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStartTimeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rosterDuty.setStartTime(null);

        // Create the RosterDuty, which fails.
        RosterDutyDTO rosterDutyDTO = rosterDutyMapper.toDto(rosterDuty);

        restRosterDutyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rosterDutyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEndTimeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rosterDuty.setEndTime(null);

        // Create the RosterDuty, which fails.
        RosterDutyDTO rosterDutyDTO = rosterDutyMapper.toDto(rosterDuty);

        restRosterDutyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rosterDutyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDutyNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rosterDuty.setDutyName(null);

        // Create the RosterDuty, which fails.
        RosterDutyDTO rosterDutyDTO = rosterDutyMapper.toDto(rosterDuty);

        restRosterDutyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rosterDutyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        rosterDuty.setStatus(null);

        // Create the RosterDuty, which fails.
        RosterDutyDTO rosterDutyDTO = rosterDutyMapper.toDto(rosterDuty);

        restRosterDutyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rosterDutyDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllRosterDuties() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList
        restRosterDutyMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(rosterDuty.getId().intValue())))
            .andExpect(jsonPath("$.[*].dutyDate").value(hasItem(DEFAULT_DUTY_DATE.toString())))
            .andExpect(jsonPath("$.[*].startTime").value(hasItem(sameInstant(DEFAULT_START_TIME))))
            .andExpect(jsonPath("$.[*].endTime").value(hasItem(sameInstant(DEFAULT_END_TIME))))
            .andExpect(jsonPath("$.[*].dutyName").value(hasItem(DEFAULT_DUTY_NAME)))
            .andExpect(jsonPath("$.[*].dutyCategory").value(hasItem(DEFAULT_DUTY_CATEGORY.toString())))
            .andExpect(jsonPath("$.[*].locationText").value(hasItem(DEFAULT_LOCATION_TEXT)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].attendanceStatus").value(hasItem(DEFAULT_ATTENDANCE_STATUS.toString())))
            .andExpect(jsonPath("$.[*].assignedAt").value(hasItem(DEFAULT_ASSIGNED_AT.toString())))
            .andExpect(jsonPath("$.[*].respondedAt").value(hasItem(DEFAULT_RESPONDED_AT.toString())))
            .andExpect(jsonPath("$.[*].declineReason").value(hasItem(DEFAULT_DECLINE_REASON)))
            .andExpect(jsonPath("$.[*].rateAmount").value(hasItem(sameNumber(DEFAULT_RATE_AMOUNT))))
            .andExpect(jsonPath("$.[*].calculatedAmount").value(hasItem(sameNumber(DEFAULT_CALCULATED_AMOUNT))))
            .andExpect(jsonPath("$.[*].paymentEligible").value(hasItem(DEFAULT_PAYMENT_ELIGIBLE)))
            .andExpect(jsonPath("$.[*].paymentGenerated").value(hasItem(DEFAULT_PAYMENT_GENERATED)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].completionNotes").value(hasItem(DEFAULT_COMPLETION_NOTES)))
            .andExpect(jsonPath("$.[*].extraData").value(hasItem(DEFAULT_EXTRA_DATA)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].archived").value(hasItem(DEFAULT_ARCHIVED)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRosterDutiesWithEagerRelationshipsIsEnabled() throws Exception {
        when(rosterDutyServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRosterDutyMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(rosterDutyServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRosterDutiesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(rosterDutyServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRosterDutyMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(rosterDutyRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getRosterDuty() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get the rosterDuty
        restRosterDutyMockMvc
            .perform(get(ENTITY_API_URL_ID, rosterDuty.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(rosterDuty.getId().intValue()))
            .andExpect(jsonPath("$.dutyDate").value(DEFAULT_DUTY_DATE.toString()))
            .andExpect(jsonPath("$.startTime").value(sameInstant(DEFAULT_START_TIME)))
            .andExpect(jsonPath("$.endTime").value(sameInstant(DEFAULT_END_TIME)))
            .andExpect(jsonPath("$.dutyName").value(DEFAULT_DUTY_NAME))
            .andExpect(jsonPath("$.dutyCategory").value(DEFAULT_DUTY_CATEGORY.toString()))
            .andExpect(jsonPath("$.locationText").value(DEFAULT_LOCATION_TEXT))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.attendanceStatus").value(DEFAULT_ATTENDANCE_STATUS.toString()))
            .andExpect(jsonPath("$.assignedAt").value(DEFAULT_ASSIGNED_AT.toString()))
            .andExpect(jsonPath("$.respondedAt").value(DEFAULT_RESPONDED_AT.toString()))
            .andExpect(jsonPath("$.declineReason").value(DEFAULT_DECLINE_REASON))
            .andExpect(jsonPath("$.rateAmount").value(sameNumber(DEFAULT_RATE_AMOUNT)))
            .andExpect(jsonPath("$.calculatedAmount").value(sameNumber(DEFAULT_CALCULATED_AMOUNT)))
            .andExpect(jsonPath("$.paymentEligible").value(DEFAULT_PAYMENT_ELIGIBLE))
            .andExpect(jsonPath("$.paymentGenerated").value(DEFAULT_PAYMENT_GENERATED))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES))
            .andExpect(jsonPath("$.completionNotes").value(DEFAULT_COMPLETION_NOTES))
            .andExpect(jsonPath("$.extraData").value(DEFAULT_EXTRA_DATA))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.archived").value(DEFAULT_ARCHIVED));
    }

    @Test
    @Transactional
    void getRosterDutiesByIdFiltering() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        Long id = rosterDuty.getId();

        defaultRosterDutyFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultRosterDutyFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultRosterDutyFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDutyDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where dutyDate equals to
        defaultRosterDutyFiltering("dutyDate.equals=" + DEFAULT_DUTY_DATE, "dutyDate.equals=" + UPDATED_DUTY_DATE);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDutyDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where dutyDate in
        defaultRosterDutyFiltering("dutyDate.in=" + DEFAULT_DUTY_DATE + "," + UPDATED_DUTY_DATE, "dutyDate.in=" + UPDATED_DUTY_DATE);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDutyDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where dutyDate is not null
        defaultRosterDutyFiltering("dutyDate.specified=true", "dutyDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDutyDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where dutyDate is greater than or equal to
        defaultRosterDutyFiltering("dutyDate.greaterThanOrEqual=" + DEFAULT_DUTY_DATE, "dutyDate.greaterThanOrEqual=" + UPDATED_DUTY_DATE);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDutyDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where dutyDate is less than or equal to
        defaultRosterDutyFiltering("dutyDate.lessThanOrEqual=" + DEFAULT_DUTY_DATE, "dutyDate.lessThanOrEqual=" + SMALLER_DUTY_DATE);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDutyDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where dutyDate is less than
        defaultRosterDutyFiltering("dutyDate.lessThan=" + UPDATED_DUTY_DATE, "dutyDate.lessThan=" + DEFAULT_DUTY_DATE);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDutyDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where dutyDate is greater than
        defaultRosterDutyFiltering("dutyDate.greaterThan=" + SMALLER_DUTY_DATE, "dutyDate.greaterThan=" + DEFAULT_DUTY_DATE);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByStartTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where startTime equals to
        defaultRosterDutyFiltering("startTime.equals=" + DEFAULT_START_TIME, "startTime.equals=" + UPDATED_START_TIME);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByStartTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where startTime in
        defaultRosterDutyFiltering("startTime.in=" + DEFAULT_START_TIME + "," + UPDATED_START_TIME, "startTime.in=" + UPDATED_START_TIME);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByStartTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where startTime is not null
        defaultRosterDutyFiltering("startTime.specified=true", "startTime.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByStartTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where startTime is greater than or equal to
        defaultRosterDutyFiltering(
            "startTime.greaterThanOrEqual=" + DEFAULT_START_TIME,
            "startTime.greaterThanOrEqual=" + UPDATED_START_TIME
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByStartTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where startTime is less than or equal to
        defaultRosterDutyFiltering("startTime.lessThanOrEqual=" + DEFAULT_START_TIME, "startTime.lessThanOrEqual=" + SMALLER_START_TIME);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByStartTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where startTime is less than
        defaultRosterDutyFiltering("startTime.lessThan=" + UPDATED_START_TIME, "startTime.lessThan=" + DEFAULT_START_TIME);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByStartTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where startTime is greater than
        defaultRosterDutyFiltering("startTime.greaterThan=" + SMALLER_START_TIME, "startTime.greaterThan=" + DEFAULT_START_TIME);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByEndTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where endTime equals to
        defaultRosterDutyFiltering("endTime.equals=" + DEFAULT_END_TIME, "endTime.equals=" + UPDATED_END_TIME);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByEndTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where endTime in
        defaultRosterDutyFiltering("endTime.in=" + DEFAULT_END_TIME + "," + UPDATED_END_TIME, "endTime.in=" + UPDATED_END_TIME);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByEndTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where endTime is not null
        defaultRosterDutyFiltering("endTime.specified=true", "endTime.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByEndTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where endTime is greater than or equal to
        defaultRosterDutyFiltering("endTime.greaterThanOrEqual=" + DEFAULT_END_TIME, "endTime.greaterThanOrEqual=" + UPDATED_END_TIME);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByEndTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where endTime is less than or equal to
        defaultRosterDutyFiltering("endTime.lessThanOrEqual=" + DEFAULT_END_TIME, "endTime.lessThanOrEqual=" + SMALLER_END_TIME);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByEndTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where endTime is less than
        defaultRosterDutyFiltering("endTime.lessThan=" + UPDATED_END_TIME, "endTime.lessThan=" + DEFAULT_END_TIME);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByEndTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where endTime is greater than
        defaultRosterDutyFiltering("endTime.greaterThan=" + SMALLER_END_TIME, "endTime.greaterThan=" + DEFAULT_END_TIME);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDutyNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where dutyName equals to
        defaultRosterDutyFiltering("dutyName.equals=" + DEFAULT_DUTY_NAME, "dutyName.equals=" + UPDATED_DUTY_NAME);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDutyNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where dutyName in
        defaultRosterDutyFiltering("dutyName.in=" + DEFAULT_DUTY_NAME + "," + UPDATED_DUTY_NAME, "dutyName.in=" + UPDATED_DUTY_NAME);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDutyNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where dutyName is not null
        defaultRosterDutyFiltering("dutyName.specified=true", "dutyName.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDutyNameContainsSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where dutyName contains
        defaultRosterDutyFiltering("dutyName.contains=" + DEFAULT_DUTY_NAME, "dutyName.contains=" + UPDATED_DUTY_NAME);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDutyNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where dutyName does not contain
        defaultRosterDutyFiltering("dutyName.doesNotContain=" + UPDATED_DUTY_NAME, "dutyName.doesNotContain=" + DEFAULT_DUTY_NAME);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDutyCategoryIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where dutyCategory equals to
        defaultRosterDutyFiltering("dutyCategory.equals=" + DEFAULT_DUTY_CATEGORY, "dutyCategory.equals=" + UPDATED_DUTY_CATEGORY);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDutyCategoryIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where dutyCategory in
        defaultRosterDutyFiltering(
            "dutyCategory.in=" + DEFAULT_DUTY_CATEGORY + "," + UPDATED_DUTY_CATEGORY,
            "dutyCategory.in=" + UPDATED_DUTY_CATEGORY
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDutyCategoryIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where dutyCategory is not null
        defaultRosterDutyFiltering("dutyCategory.specified=true", "dutyCategory.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByLocationTextIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where locationText equals to
        defaultRosterDutyFiltering("locationText.equals=" + DEFAULT_LOCATION_TEXT, "locationText.equals=" + UPDATED_LOCATION_TEXT);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByLocationTextIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where locationText in
        defaultRosterDutyFiltering(
            "locationText.in=" + DEFAULT_LOCATION_TEXT + "," + UPDATED_LOCATION_TEXT,
            "locationText.in=" + UPDATED_LOCATION_TEXT
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByLocationTextIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where locationText is not null
        defaultRosterDutyFiltering("locationText.specified=true", "locationText.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByLocationTextContainsSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where locationText contains
        defaultRosterDutyFiltering("locationText.contains=" + DEFAULT_LOCATION_TEXT, "locationText.contains=" + UPDATED_LOCATION_TEXT);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByLocationTextNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where locationText does not contain
        defaultRosterDutyFiltering(
            "locationText.doesNotContain=" + UPDATED_LOCATION_TEXT,
            "locationText.doesNotContain=" + DEFAULT_LOCATION_TEXT
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where status equals to
        defaultRosterDutyFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where status in
        defaultRosterDutyFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where status is not null
        defaultRosterDutyFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByAttendanceStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where attendanceStatus equals to
        defaultRosterDutyFiltering(
            "attendanceStatus.equals=" + DEFAULT_ATTENDANCE_STATUS,
            "attendanceStatus.equals=" + UPDATED_ATTENDANCE_STATUS
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByAttendanceStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where attendanceStatus in
        defaultRosterDutyFiltering(
            "attendanceStatus.in=" + DEFAULT_ATTENDANCE_STATUS + "," + UPDATED_ATTENDANCE_STATUS,
            "attendanceStatus.in=" + UPDATED_ATTENDANCE_STATUS
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByAttendanceStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where attendanceStatus is not null
        defaultRosterDutyFiltering("attendanceStatus.specified=true", "attendanceStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByAssignedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where assignedAt equals to
        defaultRosterDutyFiltering("assignedAt.equals=" + DEFAULT_ASSIGNED_AT, "assignedAt.equals=" + UPDATED_ASSIGNED_AT);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByAssignedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where assignedAt in
        defaultRosterDutyFiltering(
            "assignedAt.in=" + DEFAULT_ASSIGNED_AT + "," + UPDATED_ASSIGNED_AT,
            "assignedAt.in=" + UPDATED_ASSIGNED_AT
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByAssignedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where assignedAt is not null
        defaultRosterDutyFiltering("assignedAt.specified=true", "assignedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByRespondedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where respondedAt equals to
        defaultRosterDutyFiltering("respondedAt.equals=" + DEFAULT_RESPONDED_AT, "respondedAt.equals=" + UPDATED_RESPONDED_AT);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByRespondedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where respondedAt in
        defaultRosterDutyFiltering(
            "respondedAt.in=" + DEFAULT_RESPONDED_AT + "," + UPDATED_RESPONDED_AT,
            "respondedAt.in=" + UPDATED_RESPONDED_AT
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByRespondedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where respondedAt is not null
        defaultRosterDutyFiltering("respondedAt.specified=true", "respondedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDeclineReasonIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where declineReason equals to
        defaultRosterDutyFiltering("declineReason.equals=" + DEFAULT_DECLINE_REASON, "declineReason.equals=" + UPDATED_DECLINE_REASON);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDeclineReasonIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where declineReason in
        defaultRosterDutyFiltering(
            "declineReason.in=" + DEFAULT_DECLINE_REASON + "," + UPDATED_DECLINE_REASON,
            "declineReason.in=" + UPDATED_DECLINE_REASON
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDeclineReasonIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where declineReason is not null
        defaultRosterDutyFiltering("declineReason.specified=true", "declineReason.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDeclineReasonContainsSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where declineReason contains
        defaultRosterDutyFiltering("declineReason.contains=" + DEFAULT_DECLINE_REASON, "declineReason.contains=" + UPDATED_DECLINE_REASON);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByDeclineReasonNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where declineReason does not contain
        defaultRosterDutyFiltering(
            "declineReason.doesNotContain=" + UPDATED_DECLINE_REASON,
            "declineReason.doesNotContain=" + DEFAULT_DECLINE_REASON
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByRateAmountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where rateAmount equals to
        defaultRosterDutyFiltering("rateAmount.equals=" + DEFAULT_RATE_AMOUNT, "rateAmount.equals=" + UPDATED_RATE_AMOUNT);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByRateAmountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where rateAmount in
        defaultRosterDutyFiltering(
            "rateAmount.in=" + DEFAULT_RATE_AMOUNT + "," + UPDATED_RATE_AMOUNT,
            "rateAmount.in=" + UPDATED_RATE_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByRateAmountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where rateAmount is not null
        defaultRosterDutyFiltering("rateAmount.specified=true", "rateAmount.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByRateAmountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where rateAmount is greater than or equal to
        defaultRosterDutyFiltering(
            "rateAmount.greaterThanOrEqual=" + DEFAULT_RATE_AMOUNT,
            "rateAmount.greaterThanOrEqual=" + UPDATED_RATE_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByRateAmountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where rateAmount is less than or equal to
        defaultRosterDutyFiltering(
            "rateAmount.lessThanOrEqual=" + DEFAULT_RATE_AMOUNT,
            "rateAmount.lessThanOrEqual=" + SMALLER_RATE_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByRateAmountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where rateAmount is less than
        defaultRosterDutyFiltering("rateAmount.lessThan=" + UPDATED_RATE_AMOUNT, "rateAmount.lessThan=" + DEFAULT_RATE_AMOUNT);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByRateAmountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where rateAmount is greater than
        defaultRosterDutyFiltering("rateAmount.greaterThan=" + SMALLER_RATE_AMOUNT, "rateAmount.greaterThan=" + DEFAULT_RATE_AMOUNT);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByCalculatedAmountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where calculatedAmount equals to
        defaultRosterDutyFiltering(
            "calculatedAmount.equals=" + DEFAULT_CALCULATED_AMOUNT,
            "calculatedAmount.equals=" + UPDATED_CALCULATED_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByCalculatedAmountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where calculatedAmount in
        defaultRosterDutyFiltering(
            "calculatedAmount.in=" + DEFAULT_CALCULATED_AMOUNT + "," + UPDATED_CALCULATED_AMOUNT,
            "calculatedAmount.in=" + UPDATED_CALCULATED_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByCalculatedAmountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where calculatedAmount is not null
        defaultRosterDutyFiltering("calculatedAmount.specified=true", "calculatedAmount.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByCalculatedAmountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where calculatedAmount is greater than or equal to
        defaultRosterDutyFiltering(
            "calculatedAmount.greaterThanOrEqual=" + DEFAULT_CALCULATED_AMOUNT,
            "calculatedAmount.greaterThanOrEqual=" + UPDATED_CALCULATED_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByCalculatedAmountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where calculatedAmount is less than or equal to
        defaultRosterDutyFiltering(
            "calculatedAmount.lessThanOrEqual=" + DEFAULT_CALCULATED_AMOUNT,
            "calculatedAmount.lessThanOrEqual=" + SMALLER_CALCULATED_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByCalculatedAmountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where calculatedAmount is less than
        defaultRosterDutyFiltering(
            "calculatedAmount.lessThan=" + UPDATED_CALCULATED_AMOUNT,
            "calculatedAmount.lessThan=" + DEFAULT_CALCULATED_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByCalculatedAmountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where calculatedAmount is greater than
        defaultRosterDutyFiltering(
            "calculatedAmount.greaterThan=" + SMALLER_CALCULATED_AMOUNT,
            "calculatedAmount.greaterThan=" + DEFAULT_CALCULATED_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByPaymentEligibleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where paymentEligible equals to
        defaultRosterDutyFiltering(
            "paymentEligible.equals=" + DEFAULT_PAYMENT_ELIGIBLE,
            "paymentEligible.equals=" + UPDATED_PAYMENT_ELIGIBLE
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByPaymentEligibleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where paymentEligible in
        defaultRosterDutyFiltering(
            "paymentEligible.in=" + DEFAULT_PAYMENT_ELIGIBLE + "," + UPDATED_PAYMENT_ELIGIBLE,
            "paymentEligible.in=" + UPDATED_PAYMENT_ELIGIBLE
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByPaymentEligibleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where paymentEligible is not null
        defaultRosterDutyFiltering("paymentEligible.specified=true", "paymentEligible.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByPaymentGeneratedIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where paymentGenerated equals to
        defaultRosterDutyFiltering(
            "paymentGenerated.equals=" + DEFAULT_PAYMENT_GENERATED,
            "paymentGenerated.equals=" + UPDATED_PAYMENT_GENERATED
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByPaymentGeneratedIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where paymentGenerated in
        defaultRosterDutyFiltering(
            "paymentGenerated.in=" + DEFAULT_PAYMENT_GENERATED + "," + UPDATED_PAYMENT_GENERATED,
            "paymentGenerated.in=" + UPDATED_PAYMENT_GENERATED
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByPaymentGeneratedIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where paymentGenerated is not null
        defaultRosterDutyFiltering("paymentGenerated.specified=true", "paymentGenerated.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where createdDate equals to
        defaultRosterDutyFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where createdDate in
        defaultRosterDutyFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where createdDate is not null
        defaultRosterDutyFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where createdBy equals to
        defaultRosterDutyFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where createdBy in
        defaultRosterDutyFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where createdBy is not null
        defaultRosterDutyFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where createdBy contains
        defaultRosterDutyFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where createdBy does not contain
        defaultRosterDutyFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where lastModifiedDate equals to
        defaultRosterDutyFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where lastModifiedDate in
        defaultRosterDutyFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where lastModifiedDate is not null
        defaultRosterDutyFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where lastModifiedBy equals to
        defaultRosterDutyFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where lastModifiedBy in
        defaultRosterDutyFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where lastModifiedBy is not null
        defaultRosterDutyFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where lastModifiedBy contains
        defaultRosterDutyFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where lastModifiedBy does not contain
        defaultRosterDutyFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRosterDutiesByArchivedIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where archived equals to
        defaultRosterDutyFiltering("archived.equals=" + DEFAULT_ARCHIVED, "archived.equals=" + UPDATED_ARCHIVED);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByArchivedIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where archived in
        defaultRosterDutyFiltering("archived.in=" + DEFAULT_ARCHIVED + "," + UPDATED_ARCHIVED, "archived.in=" + UPDATED_ARCHIVED);
    }

    @Test
    @Transactional
    void getAllRosterDutiesByArchivedIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        // Get all the rosterDutyList where archived is not null
        defaultRosterDutyFiltering("archived.specified=true", "archived.specified=false");
    }

    @Test
    @Transactional
    void getAllRosterDutiesByAssignedGranthiIsEqualToSomething() throws Exception {
        GranthiSingh assignedGranthi;
        if (TestUtil.findAll(em, GranthiSingh.class).isEmpty()) {
            rosterDutyRepository.saveAndFlush(rosterDuty);
            assignedGranthi = GranthiSinghResourceIT.createEntity();
        } else {
            assignedGranthi = TestUtil.findAll(em, GranthiSingh.class).get(0);
        }
        em.persist(assignedGranthi);
        em.flush();
        rosterDuty.setAssignedGranthi(assignedGranthi);
        rosterDutyRepository.saveAndFlush(rosterDuty);
        Long assignedGranthiId = assignedGranthi.getId();
        // Get all the rosterDutyList where assignedGranthi equals to assignedGranthiId
        defaultRosterDutyShouldBeFound("assignedGranthiId.equals=" + assignedGranthiId);

        // Get all the rosterDutyList where assignedGranthi equals to (assignedGranthiId + 1)
        defaultRosterDutyShouldNotBeFound("assignedGranthiId.equals=" + (assignedGranthiId + 1));
    }

    @Test
    @Transactional
    void getAllRosterDutiesByBookingIsEqualToSomething() throws Exception {
        Booking booking;
        if (TestUtil.findAll(em, Booking.class).isEmpty()) {
            rosterDutyRepository.saveAndFlush(rosterDuty);
            booking = BookingResourceIT.createEntity();
        } else {
            booking = TestUtil.findAll(em, Booking.class).get(0);
        }
        em.persist(booking);
        em.flush();
        rosterDuty.setBooking(booking);
        rosterDutyRepository.saveAndFlush(rosterDuty);
        Long bookingId = booking.getId();
        // Get all the rosterDutyList where booking equals to bookingId
        defaultRosterDutyShouldBeFound("bookingId.equals=" + bookingId);

        // Get all the rosterDutyList where booking equals to (bookingId + 1)
        defaultRosterDutyShouldNotBeFound("bookingId.equals=" + (bookingId + 1));
    }

    @Test
    @Transactional
    void getAllRosterDutiesByAnandKarajBookingIsEqualToSomething() throws Exception {
        AnandKarajBooking anandKarajBooking;
        if (TestUtil.findAll(em, AnandKarajBooking.class).isEmpty()) {
            rosterDutyRepository.saveAndFlush(rosterDuty);
            anandKarajBooking = AnandKarajBookingResourceIT.createEntity();
        } else {
            anandKarajBooking = TestUtil.findAll(em, AnandKarajBooking.class).get(0);
        }
        em.persist(anandKarajBooking);
        em.flush();
        rosterDuty.setAnandKarajBooking(anandKarajBooking);
        rosterDutyRepository.saveAndFlush(rosterDuty);
        Long anandKarajBookingId = anandKarajBooking.getId();
        // Get all the rosterDutyList where anandKarajBooking equals to anandKarajBookingId
        defaultRosterDutyShouldBeFound("anandKarajBookingId.equals=" + anandKarajBookingId);

        // Get all the rosterDutyList where anandKarajBooking equals to (anandKarajBookingId + 1)
        defaultRosterDutyShouldNotBeFound("anandKarajBookingId.equals=" + (anandKarajBookingId + 1));
    }

    private void defaultRosterDutyFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultRosterDutyShouldBeFound(shouldBeFound);
        defaultRosterDutyShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultRosterDutyShouldBeFound(String filter) throws Exception {
        restRosterDutyMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(rosterDuty.getId().intValue())))
            .andExpect(jsonPath("$.[*].dutyDate").value(hasItem(DEFAULT_DUTY_DATE.toString())))
            .andExpect(jsonPath("$.[*].startTime").value(hasItem(sameInstant(DEFAULT_START_TIME))))
            .andExpect(jsonPath("$.[*].endTime").value(hasItem(sameInstant(DEFAULT_END_TIME))))
            .andExpect(jsonPath("$.[*].dutyName").value(hasItem(DEFAULT_DUTY_NAME)))
            .andExpect(jsonPath("$.[*].dutyCategory").value(hasItem(DEFAULT_DUTY_CATEGORY.toString())))
            .andExpect(jsonPath("$.[*].locationText").value(hasItem(DEFAULT_LOCATION_TEXT)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].attendanceStatus").value(hasItem(DEFAULT_ATTENDANCE_STATUS.toString())))
            .andExpect(jsonPath("$.[*].assignedAt").value(hasItem(DEFAULT_ASSIGNED_AT.toString())))
            .andExpect(jsonPath("$.[*].respondedAt").value(hasItem(DEFAULT_RESPONDED_AT.toString())))
            .andExpect(jsonPath("$.[*].declineReason").value(hasItem(DEFAULT_DECLINE_REASON)))
            .andExpect(jsonPath("$.[*].rateAmount").value(hasItem(sameNumber(DEFAULT_RATE_AMOUNT))))
            .andExpect(jsonPath("$.[*].calculatedAmount").value(hasItem(sameNumber(DEFAULT_CALCULATED_AMOUNT))))
            .andExpect(jsonPath("$.[*].paymentEligible").value(hasItem(DEFAULT_PAYMENT_ELIGIBLE)))
            .andExpect(jsonPath("$.[*].paymentGenerated").value(hasItem(DEFAULT_PAYMENT_GENERATED)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].completionNotes").value(hasItem(DEFAULT_COMPLETION_NOTES)))
            .andExpect(jsonPath("$.[*].extraData").value(hasItem(DEFAULT_EXTRA_DATA)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].archived").value(hasItem(DEFAULT_ARCHIVED)));

        // Check, that the count call also returns 1
        restRosterDutyMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultRosterDutyShouldNotBeFound(String filter) throws Exception {
        restRosterDutyMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restRosterDutyMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingRosterDuty() throws Exception {
        // Get the rosterDuty
        restRosterDutyMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRosterDuty() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rosterDuty
        RosterDuty updatedRosterDuty = rosterDutyRepository.findById(rosterDuty.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedRosterDuty are not directly saved in db
        em.detach(updatedRosterDuty);
        updatedRosterDuty
            .dutyDate(UPDATED_DUTY_DATE)
            .startTime(UPDATED_START_TIME)
            .endTime(UPDATED_END_TIME)
            .dutyName(UPDATED_DUTY_NAME)
            .dutyCategory(UPDATED_DUTY_CATEGORY)
            .locationText(UPDATED_LOCATION_TEXT)
            .status(UPDATED_STATUS)
            .attendanceStatus(UPDATED_ATTENDANCE_STATUS)
            .assignedAt(UPDATED_ASSIGNED_AT)
            .respondedAt(UPDATED_RESPONDED_AT)
            .declineReason(UPDATED_DECLINE_REASON)
            .rateAmount(UPDATED_RATE_AMOUNT)
            .calculatedAmount(UPDATED_CALCULATED_AMOUNT)
            .paymentEligible(UPDATED_PAYMENT_ELIGIBLE)
            .paymentGenerated(UPDATED_PAYMENT_GENERATED)
            .notes(UPDATED_NOTES)
            .completionNotes(UPDATED_COMPLETION_NOTES)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .archived(UPDATED_ARCHIVED);
        RosterDutyDTO rosterDutyDTO = rosterDutyMapper.toDto(updatedRosterDuty);

        restRosterDutyMockMvc
            .perform(
                put(ENTITY_API_URL_ID, rosterDutyDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(rosterDutyDTO))
            )
            .andExpect(status().isOk());

        // Validate the RosterDuty in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedRosterDutyToMatchAllProperties(updatedRosterDuty);
    }

    @Test
    @Transactional
    void putNonExistingRosterDuty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rosterDuty.setId(longCount.incrementAndGet());

        // Create the RosterDuty
        RosterDutyDTO rosterDutyDTO = rosterDutyMapper.toDto(rosterDuty);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRosterDutyMockMvc
            .perform(
                put(ENTITY_API_URL_ID, rosterDutyDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(rosterDutyDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RosterDuty in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRosterDuty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rosterDuty.setId(longCount.incrementAndGet());

        // Create the RosterDuty
        RosterDutyDTO rosterDutyDTO = rosterDutyMapper.toDto(rosterDuty);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRosterDutyMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(rosterDutyDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RosterDuty in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRosterDuty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rosterDuty.setId(longCount.incrementAndGet());

        // Create the RosterDuty
        RosterDutyDTO rosterDutyDTO = rosterDutyMapper.toDto(rosterDuty);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRosterDutyMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rosterDutyDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RosterDuty in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRosterDutyWithPatch() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rosterDuty using partial update
        RosterDuty partialUpdatedRosterDuty = new RosterDuty();
        partialUpdatedRosterDuty.setId(rosterDuty.getId());

        partialUpdatedRosterDuty
            .endTime(UPDATED_END_TIME)
            .dutyName(UPDATED_DUTY_NAME)
            .attendanceStatus(UPDATED_ATTENDANCE_STATUS)
            .assignedAt(UPDATED_ASSIGNED_AT)
            .respondedAt(UPDATED_RESPONDED_AT)
            .calculatedAmount(UPDATED_CALCULATED_AMOUNT)
            .paymentEligible(UPDATED_PAYMENT_ELIGIBLE)
            .paymentGenerated(UPDATED_PAYMENT_GENERATED)
            .completionNotes(UPDATED_COMPLETION_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .archived(UPDATED_ARCHIVED);

        restRosterDutyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRosterDuty.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRosterDuty))
            )
            .andExpect(status().isOk());

        // Validate the RosterDuty in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRosterDutyUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedRosterDuty, rosterDuty),
            getPersistedRosterDuty(rosterDuty)
        );
    }

    @Test
    @Transactional
    void fullUpdateRosterDutyWithPatch() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rosterDuty using partial update
        RosterDuty partialUpdatedRosterDuty = new RosterDuty();
        partialUpdatedRosterDuty.setId(rosterDuty.getId());

        partialUpdatedRosterDuty
            .dutyDate(UPDATED_DUTY_DATE)
            .startTime(UPDATED_START_TIME)
            .endTime(UPDATED_END_TIME)
            .dutyName(UPDATED_DUTY_NAME)
            .dutyCategory(UPDATED_DUTY_CATEGORY)
            .locationText(UPDATED_LOCATION_TEXT)
            .status(UPDATED_STATUS)
            .attendanceStatus(UPDATED_ATTENDANCE_STATUS)
            .assignedAt(UPDATED_ASSIGNED_AT)
            .respondedAt(UPDATED_RESPONDED_AT)
            .declineReason(UPDATED_DECLINE_REASON)
            .rateAmount(UPDATED_RATE_AMOUNT)
            .calculatedAmount(UPDATED_CALCULATED_AMOUNT)
            .paymentEligible(UPDATED_PAYMENT_ELIGIBLE)
            .paymentGenerated(UPDATED_PAYMENT_GENERATED)
            .notes(UPDATED_NOTES)
            .completionNotes(UPDATED_COMPLETION_NOTES)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .archived(UPDATED_ARCHIVED);

        restRosterDutyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRosterDuty.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRosterDuty))
            )
            .andExpect(status().isOk());

        // Validate the RosterDuty in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRosterDutyUpdatableFieldsEquals(partialUpdatedRosterDuty, getPersistedRosterDuty(partialUpdatedRosterDuty));
    }

    @Test
    @Transactional
    void patchNonExistingRosterDuty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rosterDuty.setId(longCount.incrementAndGet());

        // Create the RosterDuty
        RosterDutyDTO rosterDutyDTO = rosterDutyMapper.toDto(rosterDuty);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRosterDutyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, rosterDutyDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(rosterDutyDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RosterDuty in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRosterDuty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rosterDuty.setId(longCount.incrementAndGet());

        // Create the RosterDuty
        RosterDutyDTO rosterDutyDTO = rosterDutyMapper.toDto(rosterDuty);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRosterDutyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(rosterDutyDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RosterDuty in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRosterDuty() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rosterDuty.setId(longCount.incrementAndGet());

        // Create the RosterDuty
        RosterDutyDTO rosterDutyDTO = rosterDutyMapper.toDto(rosterDuty);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRosterDutyMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(rosterDutyDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RosterDuty in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRosterDuty() throws Exception {
        // Initialize the database
        insertedRosterDuty = rosterDutyRepository.saveAndFlush(rosterDuty);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the rosterDuty
        restRosterDutyMockMvc
            .perform(delete(ENTITY_API_URL_ID, rosterDuty.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return rosterDutyRepository.count();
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

    protected RosterDuty getPersistedRosterDuty(RosterDuty rosterDuty) {
        return rosterDutyRepository.findById(rosterDuty.getId()).orElseThrow();
    }

    protected void assertPersistedRosterDutyToMatchAllProperties(RosterDuty expectedRosterDuty) {
        assertRosterDutyAllPropertiesEquals(expectedRosterDuty, getPersistedRosterDuty(expectedRosterDuty));
    }

    protected void assertPersistedRosterDutyToMatchUpdatableProperties(RosterDuty expectedRosterDuty) {
        assertRosterDutyAllUpdatablePropertiesEquals(expectedRosterDuty, getPersistedRosterDuty(expectedRosterDuty));
    }
}
