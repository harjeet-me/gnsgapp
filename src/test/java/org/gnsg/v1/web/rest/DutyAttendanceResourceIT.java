package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.DutyAttendanceAsserts.*;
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
import org.gnsg.v1.domain.DutyAttendance;
import org.gnsg.v1.domain.GranthiSingh;
import org.gnsg.v1.domain.RosterDuty;
import org.gnsg.v1.domain.enumeration.AttendanceStatus;
import org.gnsg.v1.repository.DutyAttendanceRepository;
import org.gnsg.v1.service.DutyAttendanceService;
import org.gnsg.v1.service.dto.DutyAttendanceDTO;
import org.gnsg.v1.service.mapper.DutyAttendanceMapper;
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
 * Integration tests for the {@link DutyAttendanceResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class DutyAttendanceResourceIT {

    private static final LocalDate DEFAULT_ATTENDANCE_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_ATTENDANCE_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_ATTENDANCE_DATE = LocalDate.ofEpochDay(-1L);

    private static final Instant DEFAULT_CHECK_IN_TIME = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CHECK_IN_TIME = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_CHECK_OUT_TIME = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CHECK_OUT_TIME = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final AttendanceStatus DEFAULT_STATUS = AttendanceStatus.NOT_MARKED;
    private static final AttendanceStatus UPDATED_STATUS = AttendanceStatus.PRESENT;

    private static final String DEFAULT_MARKED_BY = "AAAAAAAAAA";
    private static final String UPDATED_MARKED_BY = "BBBBBBBBBB";

    private static final String DEFAULT_GPS_LOCATION = "AAAAAAAAAA";
    private static final String UPDATED_GPS_LOCATION = "BBBBBBBBBB";

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/duty-attendances";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DutyAttendanceRepository dutyAttendanceRepository;

    @Mock
    private DutyAttendanceRepository dutyAttendanceRepositoryMock;

    @Autowired
    private DutyAttendanceMapper dutyAttendanceMapper;

    @Mock
    private DutyAttendanceService dutyAttendanceServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDutyAttendanceMockMvc;

    private DutyAttendance dutyAttendance;

    private DutyAttendance insertedDutyAttendance;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DutyAttendance createEntity(EntityManager em) {
        DutyAttendance dutyAttendance = new DutyAttendance()
            .attendanceDate(DEFAULT_ATTENDANCE_DATE)
            .checkInTime(DEFAULT_CHECK_IN_TIME)
            .checkOutTime(DEFAULT_CHECK_OUT_TIME)
            .status(DEFAULT_STATUS)
            .markedBy(DEFAULT_MARKED_BY)
            .gpsLocation(DEFAULT_GPS_LOCATION)
            .notes(DEFAULT_NOTES)
            .createdDate(DEFAULT_CREATED_DATE)
            .createdBy(DEFAULT_CREATED_BY);
        // Add required entity
        GranthiSingh granthiSingh;
        if (TestUtil.findAll(em, GranthiSingh.class).isEmpty()) {
            granthiSingh = GranthiSinghResourceIT.createEntity();
            em.persist(granthiSingh);
            em.flush();
        } else {
            granthiSingh = TestUtil.findAll(em, GranthiSingh.class).get(0);
        }
        dutyAttendance.setGranthi(granthiSingh);
        return dutyAttendance;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DutyAttendance createUpdatedEntity(EntityManager em) {
        DutyAttendance updatedDutyAttendance = new DutyAttendance()
            .attendanceDate(UPDATED_ATTENDANCE_DATE)
            .checkInTime(UPDATED_CHECK_IN_TIME)
            .checkOutTime(UPDATED_CHECK_OUT_TIME)
            .status(UPDATED_STATUS)
            .markedBy(UPDATED_MARKED_BY)
            .gpsLocation(UPDATED_GPS_LOCATION)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
        // Add required entity
        GranthiSingh granthiSingh;
        if (TestUtil.findAll(em, GranthiSingh.class).isEmpty()) {
            granthiSingh = GranthiSinghResourceIT.createUpdatedEntity();
            em.persist(granthiSingh);
            em.flush();
        } else {
            granthiSingh = TestUtil.findAll(em, GranthiSingh.class).get(0);
        }
        updatedDutyAttendance.setGranthi(granthiSingh);
        return updatedDutyAttendance;
    }

    @BeforeEach
    void initTest() {
        dutyAttendance = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedDutyAttendance != null) {
            dutyAttendanceRepository.delete(insertedDutyAttendance);
            insertedDutyAttendance = null;
        }
    }

    @Test
    @Transactional
    void createDutyAttendance() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DutyAttendance
        DutyAttendanceDTO dutyAttendanceDTO = dutyAttendanceMapper.toDto(dutyAttendance);
        var returnedDutyAttendanceDTO = om.readValue(
            restDutyAttendanceMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dutyAttendanceDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DutyAttendanceDTO.class
        );

        // Validate the DutyAttendance in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDutyAttendance = dutyAttendanceMapper.toEntity(returnedDutyAttendanceDTO);
        assertDutyAttendanceUpdatableFieldsEquals(returnedDutyAttendance, getPersistedDutyAttendance(returnedDutyAttendance));

        insertedDutyAttendance = returnedDutyAttendance;
    }

    @Test
    @Transactional
    void createDutyAttendanceWithExistingId() throws Exception {
        // Create the DutyAttendance with an existing ID
        dutyAttendance.setId(1L);
        DutyAttendanceDTO dutyAttendanceDTO = dutyAttendanceMapper.toDto(dutyAttendance);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDutyAttendanceMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dutyAttendanceDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DutyAttendance in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkAttendanceDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        dutyAttendance.setAttendanceDate(null);

        // Create the DutyAttendance, which fails.
        DutyAttendanceDTO dutyAttendanceDTO = dutyAttendanceMapper.toDto(dutyAttendance);

        restDutyAttendanceMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dutyAttendanceDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        dutyAttendance.setStatus(null);

        // Create the DutyAttendance, which fails.
        DutyAttendanceDTO dutyAttendanceDTO = dutyAttendanceMapper.toDto(dutyAttendance);

        restDutyAttendanceMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dutyAttendanceDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllDutyAttendances() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList
        restDutyAttendanceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(dutyAttendance.getId().intValue())))
            .andExpect(jsonPath("$.[*].attendanceDate").value(hasItem(DEFAULT_ATTENDANCE_DATE.toString())))
            .andExpect(jsonPath("$.[*].checkInTime").value(hasItem(DEFAULT_CHECK_IN_TIME.toString())))
            .andExpect(jsonPath("$.[*].checkOutTime").value(hasItem(DEFAULT_CHECK_OUT_TIME.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].markedBy").value(hasItem(DEFAULT_MARKED_BY)))
            .andExpect(jsonPath("$.[*].gpsLocation").value(hasItem(DEFAULT_GPS_LOCATION)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllDutyAttendancesWithEagerRelationshipsIsEnabled() throws Exception {
        when(dutyAttendanceServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restDutyAttendanceMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(dutyAttendanceServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllDutyAttendancesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(dutyAttendanceServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restDutyAttendanceMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(dutyAttendanceRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getDutyAttendance() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get the dutyAttendance
        restDutyAttendanceMockMvc
            .perform(get(ENTITY_API_URL_ID, dutyAttendance.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(dutyAttendance.getId().intValue()))
            .andExpect(jsonPath("$.attendanceDate").value(DEFAULT_ATTENDANCE_DATE.toString()))
            .andExpect(jsonPath("$.checkInTime").value(DEFAULT_CHECK_IN_TIME.toString()))
            .andExpect(jsonPath("$.checkOutTime").value(DEFAULT_CHECK_OUT_TIME.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.markedBy").value(DEFAULT_MARKED_BY))
            .andExpect(jsonPath("$.gpsLocation").value(DEFAULT_GPS_LOCATION))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY));
    }

    @Test
    @Transactional
    void getDutyAttendancesByIdFiltering() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        Long id = dutyAttendance.getId();

        defaultDutyAttendanceFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultDutyAttendanceFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultDutyAttendanceFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByAttendanceDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where attendanceDate equals to
        defaultDutyAttendanceFiltering(
            "attendanceDate.equals=" + DEFAULT_ATTENDANCE_DATE,
            "attendanceDate.equals=" + UPDATED_ATTENDANCE_DATE
        );
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByAttendanceDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where attendanceDate in
        defaultDutyAttendanceFiltering(
            "attendanceDate.in=" + DEFAULT_ATTENDANCE_DATE + "," + UPDATED_ATTENDANCE_DATE,
            "attendanceDate.in=" + UPDATED_ATTENDANCE_DATE
        );
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByAttendanceDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where attendanceDate is not null
        defaultDutyAttendanceFiltering("attendanceDate.specified=true", "attendanceDate.specified=false");
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByAttendanceDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where attendanceDate is greater than or equal to
        defaultDutyAttendanceFiltering(
            "attendanceDate.greaterThanOrEqual=" + DEFAULT_ATTENDANCE_DATE,
            "attendanceDate.greaterThanOrEqual=" + UPDATED_ATTENDANCE_DATE
        );
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByAttendanceDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where attendanceDate is less than or equal to
        defaultDutyAttendanceFiltering(
            "attendanceDate.lessThanOrEqual=" + DEFAULT_ATTENDANCE_DATE,
            "attendanceDate.lessThanOrEqual=" + SMALLER_ATTENDANCE_DATE
        );
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByAttendanceDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where attendanceDate is less than
        defaultDutyAttendanceFiltering(
            "attendanceDate.lessThan=" + UPDATED_ATTENDANCE_DATE,
            "attendanceDate.lessThan=" + DEFAULT_ATTENDANCE_DATE
        );
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByAttendanceDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where attendanceDate is greater than
        defaultDutyAttendanceFiltering(
            "attendanceDate.greaterThan=" + SMALLER_ATTENDANCE_DATE,
            "attendanceDate.greaterThan=" + DEFAULT_ATTENDANCE_DATE
        );
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByCheckInTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where checkInTime equals to
        defaultDutyAttendanceFiltering("checkInTime.equals=" + DEFAULT_CHECK_IN_TIME, "checkInTime.equals=" + UPDATED_CHECK_IN_TIME);
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByCheckInTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where checkInTime in
        defaultDutyAttendanceFiltering(
            "checkInTime.in=" + DEFAULT_CHECK_IN_TIME + "," + UPDATED_CHECK_IN_TIME,
            "checkInTime.in=" + UPDATED_CHECK_IN_TIME
        );
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByCheckInTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where checkInTime is not null
        defaultDutyAttendanceFiltering("checkInTime.specified=true", "checkInTime.specified=false");
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByCheckOutTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where checkOutTime equals to
        defaultDutyAttendanceFiltering("checkOutTime.equals=" + DEFAULT_CHECK_OUT_TIME, "checkOutTime.equals=" + UPDATED_CHECK_OUT_TIME);
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByCheckOutTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where checkOutTime in
        defaultDutyAttendanceFiltering(
            "checkOutTime.in=" + DEFAULT_CHECK_OUT_TIME + "," + UPDATED_CHECK_OUT_TIME,
            "checkOutTime.in=" + UPDATED_CHECK_OUT_TIME
        );
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByCheckOutTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where checkOutTime is not null
        defaultDutyAttendanceFiltering("checkOutTime.specified=true", "checkOutTime.specified=false");
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where status equals to
        defaultDutyAttendanceFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where status in
        defaultDutyAttendanceFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where status is not null
        defaultDutyAttendanceFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByMarkedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where markedBy equals to
        defaultDutyAttendanceFiltering("markedBy.equals=" + DEFAULT_MARKED_BY, "markedBy.equals=" + UPDATED_MARKED_BY);
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByMarkedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where markedBy in
        defaultDutyAttendanceFiltering("markedBy.in=" + DEFAULT_MARKED_BY + "," + UPDATED_MARKED_BY, "markedBy.in=" + UPDATED_MARKED_BY);
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByMarkedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where markedBy is not null
        defaultDutyAttendanceFiltering("markedBy.specified=true", "markedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByMarkedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where markedBy contains
        defaultDutyAttendanceFiltering("markedBy.contains=" + DEFAULT_MARKED_BY, "markedBy.contains=" + UPDATED_MARKED_BY);
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByMarkedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where markedBy does not contain
        defaultDutyAttendanceFiltering("markedBy.doesNotContain=" + UPDATED_MARKED_BY, "markedBy.doesNotContain=" + DEFAULT_MARKED_BY);
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByGpsLocationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where gpsLocation equals to
        defaultDutyAttendanceFiltering("gpsLocation.equals=" + DEFAULT_GPS_LOCATION, "gpsLocation.equals=" + UPDATED_GPS_LOCATION);
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByGpsLocationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where gpsLocation in
        defaultDutyAttendanceFiltering(
            "gpsLocation.in=" + DEFAULT_GPS_LOCATION + "," + UPDATED_GPS_LOCATION,
            "gpsLocation.in=" + UPDATED_GPS_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByGpsLocationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where gpsLocation is not null
        defaultDutyAttendanceFiltering("gpsLocation.specified=true", "gpsLocation.specified=false");
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByGpsLocationContainsSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where gpsLocation contains
        defaultDutyAttendanceFiltering("gpsLocation.contains=" + DEFAULT_GPS_LOCATION, "gpsLocation.contains=" + UPDATED_GPS_LOCATION);
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByGpsLocationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where gpsLocation does not contain
        defaultDutyAttendanceFiltering(
            "gpsLocation.doesNotContain=" + UPDATED_GPS_LOCATION,
            "gpsLocation.doesNotContain=" + DEFAULT_GPS_LOCATION
        );
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where createdDate equals to
        defaultDutyAttendanceFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where createdDate in
        defaultDutyAttendanceFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where createdDate is not null
        defaultDutyAttendanceFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where createdBy equals to
        defaultDutyAttendanceFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where createdBy in
        defaultDutyAttendanceFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where createdBy is not null
        defaultDutyAttendanceFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where createdBy contains
        defaultDutyAttendanceFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        // Get all the dutyAttendanceList where createdBy does not contain
        defaultDutyAttendanceFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByRosterDutyIsEqualToSomething() throws Exception {
        RosterDuty rosterDuty;
        if (TestUtil.findAll(em, RosterDuty.class).isEmpty()) {
            dutyAttendanceRepository.saveAndFlush(dutyAttendance);
            rosterDuty = RosterDutyResourceIT.createEntity(em);
        } else {
            rosterDuty = TestUtil.findAll(em, RosterDuty.class).get(0);
        }
        em.persist(rosterDuty);
        em.flush();
        dutyAttendance.setRosterDuty(rosterDuty);
        dutyAttendanceRepository.saveAndFlush(dutyAttendance);
        Long rosterDutyId = rosterDuty.getId();
        // Get all the dutyAttendanceList where rosterDuty equals to rosterDutyId
        defaultDutyAttendanceShouldBeFound("rosterDutyId.equals=" + rosterDutyId);

        // Get all the dutyAttendanceList where rosterDuty equals to (rosterDutyId + 1)
        defaultDutyAttendanceShouldNotBeFound("rosterDutyId.equals=" + (rosterDutyId + 1));
    }

    @Test
    @Transactional
    void getAllDutyAttendancesByGranthiIsEqualToSomething() throws Exception {
        GranthiSingh granthi;
        if (TestUtil.findAll(em, GranthiSingh.class).isEmpty()) {
            dutyAttendanceRepository.saveAndFlush(dutyAttendance);
            granthi = GranthiSinghResourceIT.createEntity();
        } else {
            granthi = TestUtil.findAll(em, GranthiSingh.class).get(0);
        }
        em.persist(granthi);
        em.flush();
        dutyAttendance.setGranthi(granthi);
        dutyAttendanceRepository.saveAndFlush(dutyAttendance);
        Long granthiId = granthi.getId();
        // Get all the dutyAttendanceList where granthi equals to granthiId
        defaultDutyAttendanceShouldBeFound("granthiId.equals=" + granthiId);

        // Get all the dutyAttendanceList where granthi equals to (granthiId + 1)
        defaultDutyAttendanceShouldNotBeFound("granthiId.equals=" + (granthiId + 1));
    }

    private void defaultDutyAttendanceFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultDutyAttendanceShouldBeFound(shouldBeFound);
        defaultDutyAttendanceShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultDutyAttendanceShouldBeFound(String filter) throws Exception {
        restDutyAttendanceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(dutyAttendance.getId().intValue())))
            .andExpect(jsonPath("$.[*].attendanceDate").value(hasItem(DEFAULT_ATTENDANCE_DATE.toString())))
            .andExpect(jsonPath("$.[*].checkInTime").value(hasItem(DEFAULT_CHECK_IN_TIME.toString())))
            .andExpect(jsonPath("$.[*].checkOutTime").value(hasItem(DEFAULT_CHECK_OUT_TIME.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].markedBy").value(hasItem(DEFAULT_MARKED_BY)))
            .andExpect(jsonPath("$.[*].gpsLocation").value(hasItem(DEFAULT_GPS_LOCATION)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));

        // Check, that the count call also returns 1
        restDutyAttendanceMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultDutyAttendanceShouldNotBeFound(String filter) throws Exception {
        restDutyAttendanceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restDutyAttendanceMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingDutyAttendance() throws Exception {
        // Get the dutyAttendance
        restDutyAttendanceMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDutyAttendance() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dutyAttendance
        DutyAttendance updatedDutyAttendance = dutyAttendanceRepository.findById(dutyAttendance.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDutyAttendance are not directly saved in db
        em.detach(updatedDutyAttendance);
        updatedDutyAttendance
            .attendanceDate(UPDATED_ATTENDANCE_DATE)
            .checkInTime(UPDATED_CHECK_IN_TIME)
            .checkOutTime(UPDATED_CHECK_OUT_TIME)
            .status(UPDATED_STATUS)
            .markedBy(UPDATED_MARKED_BY)
            .gpsLocation(UPDATED_GPS_LOCATION)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
        DutyAttendanceDTO dutyAttendanceDTO = dutyAttendanceMapper.toDto(updatedDutyAttendance);

        restDutyAttendanceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, dutyAttendanceDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dutyAttendanceDTO))
            )
            .andExpect(status().isOk());

        // Validate the DutyAttendance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDutyAttendanceToMatchAllProperties(updatedDutyAttendance);
    }

    @Test
    @Transactional
    void putNonExistingDutyAttendance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dutyAttendance.setId(longCount.incrementAndGet());

        // Create the DutyAttendance
        DutyAttendanceDTO dutyAttendanceDTO = dutyAttendanceMapper.toDto(dutyAttendance);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDutyAttendanceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, dutyAttendanceDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dutyAttendanceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DutyAttendance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDutyAttendance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dutyAttendance.setId(longCount.incrementAndGet());

        // Create the DutyAttendance
        DutyAttendanceDTO dutyAttendanceDTO = dutyAttendanceMapper.toDto(dutyAttendance);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDutyAttendanceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dutyAttendanceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DutyAttendance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDutyAttendance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dutyAttendance.setId(longCount.incrementAndGet());

        // Create the DutyAttendance
        DutyAttendanceDTO dutyAttendanceDTO = dutyAttendanceMapper.toDto(dutyAttendance);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDutyAttendanceMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dutyAttendanceDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DutyAttendance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDutyAttendanceWithPatch() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dutyAttendance using partial update
        DutyAttendance partialUpdatedDutyAttendance = new DutyAttendance();
        partialUpdatedDutyAttendance.setId(dutyAttendance.getId());

        partialUpdatedDutyAttendance
            .attendanceDate(UPDATED_ATTENDANCE_DATE)
            .status(UPDATED_STATUS)
            .markedBy(UPDATED_MARKED_BY)
            .gpsLocation(UPDATED_GPS_LOCATION)
            .createdDate(UPDATED_CREATED_DATE);

        restDutyAttendanceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDutyAttendance.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDutyAttendance))
            )
            .andExpect(status().isOk());

        // Validate the DutyAttendance in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDutyAttendanceUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDutyAttendance, dutyAttendance),
            getPersistedDutyAttendance(dutyAttendance)
        );
    }

    @Test
    @Transactional
    void fullUpdateDutyAttendanceWithPatch() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dutyAttendance using partial update
        DutyAttendance partialUpdatedDutyAttendance = new DutyAttendance();
        partialUpdatedDutyAttendance.setId(dutyAttendance.getId());

        partialUpdatedDutyAttendance
            .attendanceDate(UPDATED_ATTENDANCE_DATE)
            .checkInTime(UPDATED_CHECK_IN_TIME)
            .checkOutTime(UPDATED_CHECK_OUT_TIME)
            .status(UPDATED_STATUS)
            .markedBy(UPDATED_MARKED_BY)
            .gpsLocation(UPDATED_GPS_LOCATION)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);

        restDutyAttendanceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDutyAttendance.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDutyAttendance))
            )
            .andExpect(status().isOk());

        // Validate the DutyAttendance in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDutyAttendanceUpdatableFieldsEquals(partialUpdatedDutyAttendance, getPersistedDutyAttendance(partialUpdatedDutyAttendance));
    }

    @Test
    @Transactional
    void patchNonExistingDutyAttendance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dutyAttendance.setId(longCount.incrementAndGet());

        // Create the DutyAttendance
        DutyAttendanceDTO dutyAttendanceDTO = dutyAttendanceMapper.toDto(dutyAttendance);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDutyAttendanceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, dutyAttendanceDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(dutyAttendanceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DutyAttendance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDutyAttendance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dutyAttendance.setId(longCount.incrementAndGet());

        // Create the DutyAttendance
        DutyAttendanceDTO dutyAttendanceDTO = dutyAttendanceMapper.toDto(dutyAttendance);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDutyAttendanceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(dutyAttendanceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DutyAttendance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDutyAttendance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dutyAttendance.setId(longCount.incrementAndGet());

        // Create the DutyAttendance
        DutyAttendanceDTO dutyAttendanceDTO = dutyAttendanceMapper.toDto(dutyAttendance);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDutyAttendanceMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(dutyAttendanceDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DutyAttendance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDutyAttendance() throws Exception {
        // Initialize the database
        insertedDutyAttendance = dutyAttendanceRepository.saveAndFlush(dutyAttendance);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the dutyAttendance
        restDutyAttendanceMockMvc
            .perform(delete(ENTITY_API_URL_ID, dutyAttendance.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return dutyAttendanceRepository.count();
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

    protected DutyAttendance getPersistedDutyAttendance(DutyAttendance dutyAttendance) {
        return dutyAttendanceRepository.findById(dutyAttendance.getId()).orElseThrow();
    }

    protected void assertPersistedDutyAttendanceToMatchAllProperties(DutyAttendance expectedDutyAttendance) {
        assertDutyAttendanceAllPropertiesEquals(expectedDutyAttendance, getPersistedDutyAttendance(expectedDutyAttendance));
    }

    protected void assertPersistedDutyAttendanceToMatchUpdatableProperties(DutyAttendance expectedDutyAttendance) {
        assertDutyAttendanceAllUpdatablePropertiesEquals(expectedDutyAttendance, getPersistedDutyAttendance(expectedDutyAttendance));
    }
}
