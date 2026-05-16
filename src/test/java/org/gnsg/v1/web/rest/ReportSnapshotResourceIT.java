package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.ReportSnapshotAsserts.*;
import static org.gnsg.v1.web.rest.TestUtil.createUpdateProxyForBean;
import static org.gnsg.v1.web.rest.TestUtil.sameNumber;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.gnsg.v1.IntegrationTest;
import org.gnsg.v1.domain.ReportSnapshot;
import org.gnsg.v1.domain.enumeration.ExportFormat;
import org.gnsg.v1.domain.enumeration.ReportType;
import org.gnsg.v1.repository.ReportSnapshotRepository;
import org.gnsg.v1.service.dto.ReportSnapshotDTO;
import org.gnsg.v1.service.mapper.ReportSnapshotMapper;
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
 * Integration tests for the {@link ReportSnapshotResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ReportSnapshotResourceIT {

    private static final ReportType DEFAULT_REPORT_TYPE = ReportType.DAILY_PROGRAMS;
    private static final ReportType UPDATED_REPORT_TYPE = ReportType.DAILY_PROGRAM_LIST;

    private static final String DEFAULT_REPORT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_REPORT_NAME = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_PERIOD_START_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PERIOD_START_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_PERIOD_START_DATE = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_PERIOD_END_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PERIOD_END_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_PERIOD_END_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_GENERATED_FOR = "AAAAAAAAAA";
    private static final String UPDATED_GENERATED_FOR = "BBBBBBBBBB";

    private static final ExportFormat DEFAULT_EXPORT_FORMAT = ExportFormat.PDF;
    private static final ExportFormat UPDATED_EXPORT_FORMAT = ExportFormat.EXCEL;

    private static final Integer DEFAULT_TOTAL_BOOKINGS = 0;
    private static final Integer UPDATED_TOTAL_BOOKINGS = 1;
    private static final Integer SMALLER_TOTAL_BOOKINGS = 0 - 1;

    private static final Integer DEFAULT_TOTAL_DUTIES = 0;
    private static final Integer UPDATED_TOTAL_DUTIES = 1;
    private static final Integer SMALLER_TOTAL_DUTIES = 0 - 1;

    private static final Integer DEFAULT_TOTAL_COMPLETED_DUTIES = 0;
    private static final Integer UPDATED_TOTAL_COMPLETED_DUTIES = 1;
    private static final Integer SMALLER_TOTAL_COMPLETED_DUTIES = 0 - 1;

    private static final Integer DEFAULT_TOTAL_DECLINED_DUTIES = 0;
    private static final Integer UPDATED_TOTAL_DECLINED_DUTIES = 1;
    private static final Integer SMALLER_TOTAL_DECLINED_DUTIES = 0 - 1;

    private static final Integer DEFAULT_TOTAL_ABSENT_DUTIES = 0;
    private static final Integer UPDATED_TOTAL_ABSENT_DUTIES = 1;
    private static final Integer SMALLER_TOTAL_ABSENT_DUTIES = 0 - 1;

    private static final BigDecimal DEFAULT_TOTAL_PAYMENT_AMOUNT = new BigDecimal(0);
    private static final BigDecimal UPDATED_TOTAL_PAYMENT_AMOUNT = new BigDecimal(1);
    private static final BigDecimal SMALLER_TOTAL_PAYMENT_AMOUNT = new BigDecimal(0 - 1);

    private static final Instant DEFAULT_GENERATED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_GENERATED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_GENERATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_GENERATED_BY = "BBBBBBBBBB";

    private static final String DEFAULT_REPORT_DATA = "AAAAAAAAAA";
    private static final String UPDATED_REPORT_DATA = "BBBBBBBBBB";

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/report-snapshots";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ReportSnapshotRepository reportSnapshotRepository;

    @Autowired
    private ReportSnapshotMapper reportSnapshotMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restReportSnapshotMockMvc;

    private ReportSnapshot reportSnapshot;

    private ReportSnapshot insertedReportSnapshot;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ReportSnapshot createEntity() {
        return new ReportSnapshot()
            .reportType(DEFAULT_REPORT_TYPE)
            .reportName(DEFAULT_REPORT_NAME)
            .periodStartDate(DEFAULT_PERIOD_START_DATE)
            .periodEndDate(DEFAULT_PERIOD_END_DATE)
            .generatedFor(DEFAULT_GENERATED_FOR)
            .exportFormat(DEFAULT_EXPORT_FORMAT)
            .totalBookings(DEFAULT_TOTAL_BOOKINGS)
            .totalDuties(DEFAULT_TOTAL_DUTIES)
            .totalCompletedDuties(DEFAULT_TOTAL_COMPLETED_DUTIES)
            .totalDeclinedDuties(DEFAULT_TOTAL_DECLINED_DUTIES)
            .totalAbsentDuties(DEFAULT_TOTAL_ABSENT_DUTIES)
            .totalPaymentAmount(DEFAULT_TOTAL_PAYMENT_AMOUNT)
            .generatedAt(DEFAULT_GENERATED_AT)
            .generatedBy(DEFAULT_GENERATED_BY)
            .reportData(DEFAULT_REPORT_DATA)
            .notes(DEFAULT_NOTES);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ReportSnapshot createUpdatedEntity() {
        return new ReportSnapshot()
            .reportType(UPDATED_REPORT_TYPE)
            .reportName(UPDATED_REPORT_NAME)
            .periodStartDate(UPDATED_PERIOD_START_DATE)
            .periodEndDate(UPDATED_PERIOD_END_DATE)
            .generatedFor(UPDATED_GENERATED_FOR)
            .exportFormat(UPDATED_EXPORT_FORMAT)
            .totalBookings(UPDATED_TOTAL_BOOKINGS)
            .totalDuties(UPDATED_TOTAL_DUTIES)
            .totalCompletedDuties(UPDATED_TOTAL_COMPLETED_DUTIES)
            .totalDeclinedDuties(UPDATED_TOTAL_DECLINED_DUTIES)
            .totalAbsentDuties(UPDATED_TOTAL_ABSENT_DUTIES)
            .totalPaymentAmount(UPDATED_TOTAL_PAYMENT_AMOUNT)
            .generatedAt(UPDATED_GENERATED_AT)
            .generatedBy(UPDATED_GENERATED_BY)
            .reportData(UPDATED_REPORT_DATA)
            .notes(UPDATED_NOTES);
    }

    @BeforeEach
    void initTest() {
        reportSnapshot = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedReportSnapshot != null) {
            reportSnapshotRepository.delete(insertedReportSnapshot);
            insertedReportSnapshot = null;
        }
    }

    @Test
    @Transactional
    void createReportSnapshot() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ReportSnapshot
        ReportSnapshotDTO reportSnapshotDTO = reportSnapshotMapper.toDto(reportSnapshot);
        var returnedReportSnapshotDTO = om.readValue(
            restReportSnapshotMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reportSnapshotDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ReportSnapshotDTO.class
        );

        // Validate the ReportSnapshot in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedReportSnapshot = reportSnapshotMapper.toEntity(returnedReportSnapshotDTO);
        assertReportSnapshotUpdatableFieldsEquals(returnedReportSnapshot, getPersistedReportSnapshot(returnedReportSnapshot));

        insertedReportSnapshot = returnedReportSnapshot;
    }

    @Test
    @Transactional
    void createReportSnapshotWithExistingId() throws Exception {
        // Create the ReportSnapshot with an existing ID
        reportSnapshot.setId(1L);
        ReportSnapshotDTO reportSnapshotDTO = reportSnapshotMapper.toDto(reportSnapshot);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restReportSnapshotMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reportSnapshotDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ReportSnapshot in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkReportTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        reportSnapshot.setReportType(null);

        // Create the ReportSnapshot, which fails.
        ReportSnapshotDTO reportSnapshotDTO = reportSnapshotMapper.toDto(reportSnapshot);

        restReportSnapshotMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reportSnapshotDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkReportNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        reportSnapshot.setReportName(null);

        // Create the ReportSnapshot, which fails.
        ReportSnapshotDTO reportSnapshotDTO = reportSnapshotMapper.toDto(reportSnapshot);

        restReportSnapshotMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reportSnapshotDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllReportSnapshots() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList
        restReportSnapshotMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(reportSnapshot.getId().intValue())))
            .andExpect(jsonPath("$.[*].reportType").value(hasItem(DEFAULT_REPORT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].reportName").value(hasItem(DEFAULT_REPORT_NAME)))
            .andExpect(jsonPath("$.[*].periodStartDate").value(hasItem(DEFAULT_PERIOD_START_DATE.toString())))
            .andExpect(jsonPath("$.[*].periodEndDate").value(hasItem(DEFAULT_PERIOD_END_DATE.toString())))
            .andExpect(jsonPath("$.[*].generatedFor").value(hasItem(DEFAULT_GENERATED_FOR)))
            .andExpect(jsonPath("$.[*].exportFormat").value(hasItem(DEFAULT_EXPORT_FORMAT.toString())))
            .andExpect(jsonPath("$.[*].totalBookings").value(hasItem(DEFAULT_TOTAL_BOOKINGS)))
            .andExpect(jsonPath("$.[*].totalDuties").value(hasItem(DEFAULT_TOTAL_DUTIES)))
            .andExpect(jsonPath("$.[*].totalCompletedDuties").value(hasItem(DEFAULT_TOTAL_COMPLETED_DUTIES)))
            .andExpect(jsonPath("$.[*].totalDeclinedDuties").value(hasItem(DEFAULT_TOTAL_DECLINED_DUTIES)))
            .andExpect(jsonPath("$.[*].totalAbsentDuties").value(hasItem(DEFAULT_TOTAL_ABSENT_DUTIES)))
            .andExpect(jsonPath("$.[*].totalPaymentAmount").value(hasItem(sameNumber(DEFAULT_TOTAL_PAYMENT_AMOUNT))))
            .andExpect(jsonPath("$.[*].generatedAt").value(hasItem(DEFAULT_GENERATED_AT.toString())))
            .andExpect(jsonPath("$.[*].generatedBy").value(hasItem(DEFAULT_GENERATED_BY)))
            .andExpect(jsonPath("$.[*].reportData").value(hasItem(DEFAULT_REPORT_DATA)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)));
    }

    @Test
    @Transactional
    void getReportSnapshot() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get the reportSnapshot
        restReportSnapshotMockMvc
            .perform(get(ENTITY_API_URL_ID, reportSnapshot.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(reportSnapshot.getId().intValue()))
            .andExpect(jsonPath("$.reportType").value(DEFAULT_REPORT_TYPE.toString()))
            .andExpect(jsonPath("$.reportName").value(DEFAULT_REPORT_NAME))
            .andExpect(jsonPath("$.periodStartDate").value(DEFAULT_PERIOD_START_DATE.toString()))
            .andExpect(jsonPath("$.periodEndDate").value(DEFAULT_PERIOD_END_DATE.toString()))
            .andExpect(jsonPath("$.generatedFor").value(DEFAULT_GENERATED_FOR))
            .andExpect(jsonPath("$.exportFormat").value(DEFAULT_EXPORT_FORMAT.toString()))
            .andExpect(jsonPath("$.totalBookings").value(DEFAULT_TOTAL_BOOKINGS))
            .andExpect(jsonPath("$.totalDuties").value(DEFAULT_TOTAL_DUTIES))
            .andExpect(jsonPath("$.totalCompletedDuties").value(DEFAULT_TOTAL_COMPLETED_DUTIES))
            .andExpect(jsonPath("$.totalDeclinedDuties").value(DEFAULT_TOTAL_DECLINED_DUTIES))
            .andExpect(jsonPath("$.totalAbsentDuties").value(DEFAULT_TOTAL_ABSENT_DUTIES))
            .andExpect(jsonPath("$.totalPaymentAmount").value(sameNumber(DEFAULT_TOTAL_PAYMENT_AMOUNT)))
            .andExpect(jsonPath("$.generatedAt").value(DEFAULT_GENERATED_AT.toString()))
            .andExpect(jsonPath("$.generatedBy").value(DEFAULT_GENERATED_BY))
            .andExpect(jsonPath("$.reportData").value(DEFAULT_REPORT_DATA))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES));
    }

    @Test
    @Transactional
    void getReportSnapshotsByIdFiltering() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        Long id = reportSnapshot.getId();

        defaultReportSnapshotFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultReportSnapshotFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultReportSnapshotFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByReportTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where reportType equals to
        defaultReportSnapshotFiltering("reportType.equals=" + DEFAULT_REPORT_TYPE, "reportType.equals=" + UPDATED_REPORT_TYPE);
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByReportTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where reportType in
        defaultReportSnapshotFiltering(
            "reportType.in=" + DEFAULT_REPORT_TYPE + "," + UPDATED_REPORT_TYPE,
            "reportType.in=" + UPDATED_REPORT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByReportTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where reportType is not null
        defaultReportSnapshotFiltering("reportType.specified=true", "reportType.specified=false");
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByReportNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where reportName equals to
        defaultReportSnapshotFiltering("reportName.equals=" + DEFAULT_REPORT_NAME, "reportName.equals=" + UPDATED_REPORT_NAME);
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByReportNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where reportName in
        defaultReportSnapshotFiltering(
            "reportName.in=" + DEFAULT_REPORT_NAME + "," + UPDATED_REPORT_NAME,
            "reportName.in=" + UPDATED_REPORT_NAME
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByReportNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where reportName is not null
        defaultReportSnapshotFiltering("reportName.specified=true", "reportName.specified=false");
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByReportNameContainsSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where reportName contains
        defaultReportSnapshotFiltering("reportName.contains=" + DEFAULT_REPORT_NAME, "reportName.contains=" + UPDATED_REPORT_NAME);
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByReportNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where reportName does not contain
        defaultReportSnapshotFiltering(
            "reportName.doesNotContain=" + UPDATED_REPORT_NAME,
            "reportName.doesNotContain=" + DEFAULT_REPORT_NAME
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByPeriodStartDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where periodStartDate equals to
        defaultReportSnapshotFiltering(
            "periodStartDate.equals=" + DEFAULT_PERIOD_START_DATE,
            "periodStartDate.equals=" + UPDATED_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByPeriodStartDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where periodStartDate in
        defaultReportSnapshotFiltering(
            "periodStartDate.in=" + DEFAULT_PERIOD_START_DATE + "," + UPDATED_PERIOD_START_DATE,
            "periodStartDate.in=" + UPDATED_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByPeriodStartDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where periodStartDate is not null
        defaultReportSnapshotFiltering("periodStartDate.specified=true", "periodStartDate.specified=false");
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByPeriodStartDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where periodStartDate is greater than or equal to
        defaultReportSnapshotFiltering(
            "periodStartDate.greaterThanOrEqual=" + DEFAULT_PERIOD_START_DATE,
            "periodStartDate.greaterThanOrEqual=" + UPDATED_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByPeriodStartDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where periodStartDate is less than or equal to
        defaultReportSnapshotFiltering(
            "periodStartDate.lessThanOrEqual=" + DEFAULT_PERIOD_START_DATE,
            "periodStartDate.lessThanOrEqual=" + SMALLER_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByPeriodStartDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where periodStartDate is less than
        defaultReportSnapshotFiltering(
            "periodStartDate.lessThan=" + UPDATED_PERIOD_START_DATE,
            "periodStartDate.lessThan=" + DEFAULT_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByPeriodStartDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where periodStartDate is greater than
        defaultReportSnapshotFiltering(
            "periodStartDate.greaterThan=" + SMALLER_PERIOD_START_DATE,
            "periodStartDate.greaterThan=" + DEFAULT_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByPeriodEndDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where periodEndDate equals to
        defaultReportSnapshotFiltering(
            "periodEndDate.equals=" + DEFAULT_PERIOD_END_DATE,
            "periodEndDate.equals=" + UPDATED_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByPeriodEndDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where periodEndDate in
        defaultReportSnapshotFiltering(
            "periodEndDate.in=" + DEFAULT_PERIOD_END_DATE + "," + UPDATED_PERIOD_END_DATE,
            "periodEndDate.in=" + UPDATED_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByPeriodEndDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where periodEndDate is not null
        defaultReportSnapshotFiltering("periodEndDate.specified=true", "periodEndDate.specified=false");
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByPeriodEndDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where periodEndDate is greater than or equal to
        defaultReportSnapshotFiltering(
            "periodEndDate.greaterThanOrEqual=" + DEFAULT_PERIOD_END_DATE,
            "periodEndDate.greaterThanOrEqual=" + UPDATED_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByPeriodEndDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where periodEndDate is less than or equal to
        defaultReportSnapshotFiltering(
            "periodEndDate.lessThanOrEqual=" + DEFAULT_PERIOD_END_DATE,
            "periodEndDate.lessThanOrEqual=" + SMALLER_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByPeriodEndDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where periodEndDate is less than
        defaultReportSnapshotFiltering(
            "periodEndDate.lessThan=" + UPDATED_PERIOD_END_DATE,
            "periodEndDate.lessThan=" + DEFAULT_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByPeriodEndDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where periodEndDate is greater than
        defaultReportSnapshotFiltering(
            "periodEndDate.greaterThan=" + SMALLER_PERIOD_END_DATE,
            "periodEndDate.greaterThan=" + DEFAULT_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByGeneratedForIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where generatedFor equals to
        defaultReportSnapshotFiltering("generatedFor.equals=" + DEFAULT_GENERATED_FOR, "generatedFor.equals=" + UPDATED_GENERATED_FOR);
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByGeneratedForIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where generatedFor in
        defaultReportSnapshotFiltering(
            "generatedFor.in=" + DEFAULT_GENERATED_FOR + "," + UPDATED_GENERATED_FOR,
            "generatedFor.in=" + UPDATED_GENERATED_FOR
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByGeneratedForIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where generatedFor is not null
        defaultReportSnapshotFiltering("generatedFor.specified=true", "generatedFor.specified=false");
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByGeneratedForContainsSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where generatedFor contains
        defaultReportSnapshotFiltering("generatedFor.contains=" + DEFAULT_GENERATED_FOR, "generatedFor.contains=" + UPDATED_GENERATED_FOR);
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByGeneratedForNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where generatedFor does not contain
        defaultReportSnapshotFiltering(
            "generatedFor.doesNotContain=" + UPDATED_GENERATED_FOR,
            "generatedFor.doesNotContain=" + DEFAULT_GENERATED_FOR
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByExportFormatIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where exportFormat equals to
        defaultReportSnapshotFiltering("exportFormat.equals=" + DEFAULT_EXPORT_FORMAT, "exportFormat.equals=" + UPDATED_EXPORT_FORMAT);
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByExportFormatIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where exportFormat in
        defaultReportSnapshotFiltering(
            "exportFormat.in=" + DEFAULT_EXPORT_FORMAT + "," + UPDATED_EXPORT_FORMAT,
            "exportFormat.in=" + UPDATED_EXPORT_FORMAT
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByExportFormatIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where exportFormat is not null
        defaultReportSnapshotFiltering("exportFormat.specified=true", "exportFormat.specified=false");
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalBookingsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalBookings equals to
        defaultReportSnapshotFiltering("totalBookings.equals=" + DEFAULT_TOTAL_BOOKINGS, "totalBookings.equals=" + UPDATED_TOTAL_BOOKINGS);
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalBookingsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalBookings in
        defaultReportSnapshotFiltering(
            "totalBookings.in=" + DEFAULT_TOTAL_BOOKINGS + "," + UPDATED_TOTAL_BOOKINGS,
            "totalBookings.in=" + UPDATED_TOTAL_BOOKINGS
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalBookingsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalBookings is not null
        defaultReportSnapshotFiltering("totalBookings.specified=true", "totalBookings.specified=false");
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalBookingsIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalBookings is greater than or equal to
        defaultReportSnapshotFiltering(
            "totalBookings.greaterThanOrEqual=" + DEFAULT_TOTAL_BOOKINGS,
            "totalBookings.greaterThanOrEqual=" + UPDATED_TOTAL_BOOKINGS
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalBookingsIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalBookings is less than or equal to
        defaultReportSnapshotFiltering(
            "totalBookings.lessThanOrEqual=" + DEFAULT_TOTAL_BOOKINGS,
            "totalBookings.lessThanOrEqual=" + SMALLER_TOTAL_BOOKINGS
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalBookingsIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalBookings is less than
        defaultReportSnapshotFiltering(
            "totalBookings.lessThan=" + UPDATED_TOTAL_BOOKINGS,
            "totalBookings.lessThan=" + DEFAULT_TOTAL_BOOKINGS
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalBookingsIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalBookings is greater than
        defaultReportSnapshotFiltering(
            "totalBookings.greaterThan=" + SMALLER_TOTAL_BOOKINGS,
            "totalBookings.greaterThan=" + DEFAULT_TOTAL_BOOKINGS
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalDutiesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalDuties equals to
        defaultReportSnapshotFiltering("totalDuties.equals=" + DEFAULT_TOTAL_DUTIES, "totalDuties.equals=" + UPDATED_TOTAL_DUTIES);
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalDutiesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalDuties in
        defaultReportSnapshotFiltering(
            "totalDuties.in=" + DEFAULT_TOTAL_DUTIES + "," + UPDATED_TOTAL_DUTIES,
            "totalDuties.in=" + UPDATED_TOTAL_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalDutiesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalDuties is not null
        defaultReportSnapshotFiltering("totalDuties.specified=true", "totalDuties.specified=false");
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalDutiesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalDuties is greater than or equal to
        defaultReportSnapshotFiltering(
            "totalDuties.greaterThanOrEqual=" + DEFAULT_TOTAL_DUTIES,
            "totalDuties.greaterThanOrEqual=" + UPDATED_TOTAL_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalDutiesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalDuties is less than or equal to
        defaultReportSnapshotFiltering(
            "totalDuties.lessThanOrEqual=" + DEFAULT_TOTAL_DUTIES,
            "totalDuties.lessThanOrEqual=" + SMALLER_TOTAL_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalDutiesIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalDuties is less than
        defaultReportSnapshotFiltering("totalDuties.lessThan=" + UPDATED_TOTAL_DUTIES, "totalDuties.lessThan=" + DEFAULT_TOTAL_DUTIES);
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalDutiesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalDuties is greater than
        defaultReportSnapshotFiltering(
            "totalDuties.greaterThan=" + SMALLER_TOTAL_DUTIES,
            "totalDuties.greaterThan=" + DEFAULT_TOTAL_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalCompletedDutiesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalCompletedDuties equals to
        defaultReportSnapshotFiltering(
            "totalCompletedDuties.equals=" + DEFAULT_TOTAL_COMPLETED_DUTIES,
            "totalCompletedDuties.equals=" + UPDATED_TOTAL_COMPLETED_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalCompletedDutiesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalCompletedDuties in
        defaultReportSnapshotFiltering(
            "totalCompletedDuties.in=" + DEFAULT_TOTAL_COMPLETED_DUTIES + "," + UPDATED_TOTAL_COMPLETED_DUTIES,
            "totalCompletedDuties.in=" + UPDATED_TOTAL_COMPLETED_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalCompletedDutiesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalCompletedDuties is not null
        defaultReportSnapshotFiltering("totalCompletedDuties.specified=true", "totalCompletedDuties.specified=false");
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalCompletedDutiesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalCompletedDuties is greater than or equal to
        defaultReportSnapshotFiltering(
            "totalCompletedDuties.greaterThanOrEqual=" + DEFAULT_TOTAL_COMPLETED_DUTIES,
            "totalCompletedDuties.greaterThanOrEqual=" + UPDATED_TOTAL_COMPLETED_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalCompletedDutiesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalCompletedDuties is less than or equal to
        defaultReportSnapshotFiltering(
            "totalCompletedDuties.lessThanOrEqual=" + DEFAULT_TOTAL_COMPLETED_DUTIES,
            "totalCompletedDuties.lessThanOrEqual=" + SMALLER_TOTAL_COMPLETED_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalCompletedDutiesIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalCompletedDuties is less than
        defaultReportSnapshotFiltering(
            "totalCompletedDuties.lessThan=" + UPDATED_TOTAL_COMPLETED_DUTIES,
            "totalCompletedDuties.lessThan=" + DEFAULT_TOTAL_COMPLETED_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalCompletedDutiesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalCompletedDuties is greater than
        defaultReportSnapshotFiltering(
            "totalCompletedDuties.greaterThan=" + SMALLER_TOTAL_COMPLETED_DUTIES,
            "totalCompletedDuties.greaterThan=" + DEFAULT_TOTAL_COMPLETED_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalDeclinedDutiesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalDeclinedDuties equals to
        defaultReportSnapshotFiltering(
            "totalDeclinedDuties.equals=" + DEFAULT_TOTAL_DECLINED_DUTIES,
            "totalDeclinedDuties.equals=" + UPDATED_TOTAL_DECLINED_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalDeclinedDutiesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalDeclinedDuties in
        defaultReportSnapshotFiltering(
            "totalDeclinedDuties.in=" + DEFAULT_TOTAL_DECLINED_DUTIES + "," + UPDATED_TOTAL_DECLINED_DUTIES,
            "totalDeclinedDuties.in=" + UPDATED_TOTAL_DECLINED_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalDeclinedDutiesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalDeclinedDuties is not null
        defaultReportSnapshotFiltering("totalDeclinedDuties.specified=true", "totalDeclinedDuties.specified=false");
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalDeclinedDutiesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalDeclinedDuties is greater than or equal to
        defaultReportSnapshotFiltering(
            "totalDeclinedDuties.greaterThanOrEqual=" + DEFAULT_TOTAL_DECLINED_DUTIES,
            "totalDeclinedDuties.greaterThanOrEqual=" + UPDATED_TOTAL_DECLINED_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalDeclinedDutiesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalDeclinedDuties is less than or equal to
        defaultReportSnapshotFiltering(
            "totalDeclinedDuties.lessThanOrEqual=" + DEFAULT_TOTAL_DECLINED_DUTIES,
            "totalDeclinedDuties.lessThanOrEqual=" + SMALLER_TOTAL_DECLINED_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalDeclinedDutiesIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalDeclinedDuties is less than
        defaultReportSnapshotFiltering(
            "totalDeclinedDuties.lessThan=" + UPDATED_TOTAL_DECLINED_DUTIES,
            "totalDeclinedDuties.lessThan=" + DEFAULT_TOTAL_DECLINED_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalDeclinedDutiesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalDeclinedDuties is greater than
        defaultReportSnapshotFiltering(
            "totalDeclinedDuties.greaterThan=" + SMALLER_TOTAL_DECLINED_DUTIES,
            "totalDeclinedDuties.greaterThan=" + DEFAULT_TOTAL_DECLINED_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalAbsentDutiesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalAbsentDuties equals to
        defaultReportSnapshotFiltering(
            "totalAbsentDuties.equals=" + DEFAULT_TOTAL_ABSENT_DUTIES,
            "totalAbsentDuties.equals=" + UPDATED_TOTAL_ABSENT_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalAbsentDutiesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalAbsentDuties in
        defaultReportSnapshotFiltering(
            "totalAbsentDuties.in=" + DEFAULT_TOTAL_ABSENT_DUTIES + "," + UPDATED_TOTAL_ABSENT_DUTIES,
            "totalAbsentDuties.in=" + UPDATED_TOTAL_ABSENT_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalAbsentDutiesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalAbsentDuties is not null
        defaultReportSnapshotFiltering("totalAbsentDuties.specified=true", "totalAbsentDuties.specified=false");
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalAbsentDutiesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalAbsentDuties is greater than or equal to
        defaultReportSnapshotFiltering(
            "totalAbsentDuties.greaterThanOrEqual=" + DEFAULT_TOTAL_ABSENT_DUTIES,
            "totalAbsentDuties.greaterThanOrEqual=" + UPDATED_TOTAL_ABSENT_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalAbsentDutiesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalAbsentDuties is less than or equal to
        defaultReportSnapshotFiltering(
            "totalAbsentDuties.lessThanOrEqual=" + DEFAULT_TOTAL_ABSENT_DUTIES,
            "totalAbsentDuties.lessThanOrEqual=" + SMALLER_TOTAL_ABSENT_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalAbsentDutiesIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalAbsentDuties is less than
        defaultReportSnapshotFiltering(
            "totalAbsentDuties.lessThan=" + UPDATED_TOTAL_ABSENT_DUTIES,
            "totalAbsentDuties.lessThan=" + DEFAULT_TOTAL_ABSENT_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalAbsentDutiesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalAbsentDuties is greater than
        defaultReportSnapshotFiltering(
            "totalAbsentDuties.greaterThan=" + SMALLER_TOTAL_ABSENT_DUTIES,
            "totalAbsentDuties.greaterThan=" + DEFAULT_TOTAL_ABSENT_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalPaymentAmountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalPaymentAmount equals to
        defaultReportSnapshotFiltering(
            "totalPaymentAmount.equals=" + DEFAULT_TOTAL_PAYMENT_AMOUNT,
            "totalPaymentAmount.equals=" + UPDATED_TOTAL_PAYMENT_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalPaymentAmountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalPaymentAmount in
        defaultReportSnapshotFiltering(
            "totalPaymentAmount.in=" + DEFAULT_TOTAL_PAYMENT_AMOUNT + "," + UPDATED_TOTAL_PAYMENT_AMOUNT,
            "totalPaymentAmount.in=" + UPDATED_TOTAL_PAYMENT_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalPaymentAmountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalPaymentAmount is not null
        defaultReportSnapshotFiltering("totalPaymentAmount.specified=true", "totalPaymentAmount.specified=false");
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalPaymentAmountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalPaymentAmount is greater than or equal to
        defaultReportSnapshotFiltering(
            "totalPaymentAmount.greaterThanOrEqual=" + DEFAULT_TOTAL_PAYMENT_AMOUNT,
            "totalPaymentAmount.greaterThanOrEqual=" + UPDATED_TOTAL_PAYMENT_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalPaymentAmountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalPaymentAmount is less than or equal to
        defaultReportSnapshotFiltering(
            "totalPaymentAmount.lessThanOrEqual=" + DEFAULT_TOTAL_PAYMENT_AMOUNT,
            "totalPaymentAmount.lessThanOrEqual=" + SMALLER_TOTAL_PAYMENT_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalPaymentAmountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalPaymentAmount is less than
        defaultReportSnapshotFiltering(
            "totalPaymentAmount.lessThan=" + UPDATED_TOTAL_PAYMENT_AMOUNT,
            "totalPaymentAmount.lessThan=" + DEFAULT_TOTAL_PAYMENT_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByTotalPaymentAmountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where totalPaymentAmount is greater than
        defaultReportSnapshotFiltering(
            "totalPaymentAmount.greaterThan=" + SMALLER_TOTAL_PAYMENT_AMOUNT,
            "totalPaymentAmount.greaterThan=" + DEFAULT_TOTAL_PAYMENT_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByGeneratedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where generatedAt equals to
        defaultReportSnapshotFiltering("generatedAt.equals=" + DEFAULT_GENERATED_AT, "generatedAt.equals=" + UPDATED_GENERATED_AT);
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByGeneratedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where generatedAt in
        defaultReportSnapshotFiltering(
            "generatedAt.in=" + DEFAULT_GENERATED_AT + "," + UPDATED_GENERATED_AT,
            "generatedAt.in=" + UPDATED_GENERATED_AT
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByGeneratedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where generatedAt is not null
        defaultReportSnapshotFiltering("generatedAt.specified=true", "generatedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByGeneratedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where generatedBy equals to
        defaultReportSnapshotFiltering("generatedBy.equals=" + DEFAULT_GENERATED_BY, "generatedBy.equals=" + UPDATED_GENERATED_BY);
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByGeneratedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where generatedBy in
        defaultReportSnapshotFiltering(
            "generatedBy.in=" + DEFAULT_GENERATED_BY + "," + UPDATED_GENERATED_BY,
            "generatedBy.in=" + UPDATED_GENERATED_BY
        );
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByGeneratedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where generatedBy is not null
        defaultReportSnapshotFiltering("generatedBy.specified=true", "generatedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByGeneratedByContainsSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where generatedBy contains
        defaultReportSnapshotFiltering("generatedBy.contains=" + DEFAULT_GENERATED_BY, "generatedBy.contains=" + UPDATED_GENERATED_BY);
    }

    @Test
    @Transactional
    void getAllReportSnapshotsByGeneratedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        // Get all the reportSnapshotList where generatedBy does not contain
        defaultReportSnapshotFiltering(
            "generatedBy.doesNotContain=" + UPDATED_GENERATED_BY,
            "generatedBy.doesNotContain=" + DEFAULT_GENERATED_BY
        );
    }

    private void defaultReportSnapshotFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultReportSnapshotShouldBeFound(shouldBeFound);
        defaultReportSnapshotShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultReportSnapshotShouldBeFound(String filter) throws Exception {
        restReportSnapshotMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(reportSnapshot.getId().intValue())))
            .andExpect(jsonPath("$.[*].reportType").value(hasItem(DEFAULT_REPORT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].reportName").value(hasItem(DEFAULT_REPORT_NAME)))
            .andExpect(jsonPath("$.[*].periodStartDate").value(hasItem(DEFAULT_PERIOD_START_DATE.toString())))
            .andExpect(jsonPath("$.[*].periodEndDate").value(hasItem(DEFAULT_PERIOD_END_DATE.toString())))
            .andExpect(jsonPath("$.[*].generatedFor").value(hasItem(DEFAULT_GENERATED_FOR)))
            .andExpect(jsonPath("$.[*].exportFormat").value(hasItem(DEFAULT_EXPORT_FORMAT.toString())))
            .andExpect(jsonPath("$.[*].totalBookings").value(hasItem(DEFAULT_TOTAL_BOOKINGS)))
            .andExpect(jsonPath("$.[*].totalDuties").value(hasItem(DEFAULT_TOTAL_DUTIES)))
            .andExpect(jsonPath("$.[*].totalCompletedDuties").value(hasItem(DEFAULT_TOTAL_COMPLETED_DUTIES)))
            .andExpect(jsonPath("$.[*].totalDeclinedDuties").value(hasItem(DEFAULT_TOTAL_DECLINED_DUTIES)))
            .andExpect(jsonPath("$.[*].totalAbsentDuties").value(hasItem(DEFAULT_TOTAL_ABSENT_DUTIES)))
            .andExpect(jsonPath("$.[*].totalPaymentAmount").value(hasItem(sameNumber(DEFAULT_TOTAL_PAYMENT_AMOUNT))))
            .andExpect(jsonPath("$.[*].generatedAt").value(hasItem(DEFAULT_GENERATED_AT.toString())))
            .andExpect(jsonPath("$.[*].generatedBy").value(hasItem(DEFAULT_GENERATED_BY)))
            .andExpect(jsonPath("$.[*].reportData").value(hasItem(DEFAULT_REPORT_DATA)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)));

        // Check, that the count call also returns 1
        restReportSnapshotMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultReportSnapshotShouldNotBeFound(String filter) throws Exception {
        restReportSnapshotMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restReportSnapshotMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingReportSnapshot() throws Exception {
        // Get the reportSnapshot
        restReportSnapshotMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingReportSnapshot() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the reportSnapshot
        ReportSnapshot updatedReportSnapshot = reportSnapshotRepository.findById(reportSnapshot.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedReportSnapshot are not directly saved in db
        em.detach(updatedReportSnapshot);
        updatedReportSnapshot
            .reportType(UPDATED_REPORT_TYPE)
            .reportName(UPDATED_REPORT_NAME)
            .periodStartDate(UPDATED_PERIOD_START_DATE)
            .periodEndDate(UPDATED_PERIOD_END_DATE)
            .generatedFor(UPDATED_GENERATED_FOR)
            .exportFormat(UPDATED_EXPORT_FORMAT)
            .totalBookings(UPDATED_TOTAL_BOOKINGS)
            .totalDuties(UPDATED_TOTAL_DUTIES)
            .totalCompletedDuties(UPDATED_TOTAL_COMPLETED_DUTIES)
            .totalDeclinedDuties(UPDATED_TOTAL_DECLINED_DUTIES)
            .totalAbsentDuties(UPDATED_TOTAL_ABSENT_DUTIES)
            .totalPaymentAmount(UPDATED_TOTAL_PAYMENT_AMOUNT)
            .generatedAt(UPDATED_GENERATED_AT)
            .generatedBy(UPDATED_GENERATED_BY)
            .reportData(UPDATED_REPORT_DATA)
            .notes(UPDATED_NOTES);
        ReportSnapshotDTO reportSnapshotDTO = reportSnapshotMapper.toDto(updatedReportSnapshot);

        restReportSnapshotMockMvc
            .perform(
                put(ENTITY_API_URL_ID, reportSnapshotDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(reportSnapshotDTO))
            )
            .andExpect(status().isOk());

        // Validate the ReportSnapshot in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedReportSnapshotToMatchAllProperties(updatedReportSnapshot);
    }

    @Test
    @Transactional
    void putNonExistingReportSnapshot() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportSnapshot.setId(longCount.incrementAndGet());

        // Create the ReportSnapshot
        ReportSnapshotDTO reportSnapshotDTO = reportSnapshotMapper.toDto(reportSnapshot);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restReportSnapshotMockMvc
            .perform(
                put(ENTITY_API_URL_ID, reportSnapshotDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(reportSnapshotDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReportSnapshot in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchReportSnapshot() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportSnapshot.setId(longCount.incrementAndGet());

        // Create the ReportSnapshot
        ReportSnapshotDTO reportSnapshotDTO = reportSnapshotMapper.toDto(reportSnapshot);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReportSnapshotMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(reportSnapshotDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReportSnapshot in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamReportSnapshot() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportSnapshot.setId(longCount.incrementAndGet());

        // Create the ReportSnapshot
        ReportSnapshotDTO reportSnapshotDTO = reportSnapshotMapper.toDto(reportSnapshot);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReportSnapshotMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reportSnapshotDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ReportSnapshot in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateReportSnapshotWithPatch() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the reportSnapshot using partial update
        ReportSnapshot partialUpdatedReportSnapshot = new ReportSnapshot();
        partialUpdatedReportSnapshot.setId(reportSnapshot.getId());

        partialUpdatedReportSnapshot
            .periodStartDate(UPDATED_PERIOD_START_DATE)
            .periodEndDate(UPDATED_PERIOD_END_DATE)
            .generatedFor(UPDATED_GENERATED_FOR)
            .exportFormat(UPDATED_EXPORT_FORMAT)
            .totalDeclinedDuties(UPDATED_TOTAL_DECLINED_DUTIES)
            .totalAbsentDuties(UPDATED_TOTAL_ABSENT_DUTIES)
            .totalPaymentAmount(UPDATED_TOTAL_PAYMENT_AMOUNT)
            .generatedAt(UPDATED_GENERATED_AT)
            .generatedBy(UPDATED_GENERATED_BY)
            .reportData(UPDATED_REPORT_DATA);

        restReportSnapshotMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedReportSnapshot.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedReportSnapshot))
            )
            .andExpect(status().isOk());

        // Validate the ReportSnapshot in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertReportSnapshotUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedReportSnapshot, reportSnapshot),
            getPersistedReportSnapshot(reportSnapshot)
        );
    }

    @Test
    @Transactional
    void fullUpdateReportSnapshotWithPatch() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the reportSnapshot using partial update
        ReportSnapshot partialUpdatedReportSnapshot = new ReportSnapshot();
        partialUpdatedReportSnapshot.setId(reportSnapshot.getId());

        partialUpdatedReportSnapshot
            .reportType(UPDATED_REPORT_TYPE)
            .reportName(UPDATED_REPORT_NAME)
            .periodStartDate(UPDATED_PERIOD_START_DATE)
            .periodEndDate(UPDATED_PERIOD_END_DATE)
            .generatedFor(UPDATED_GENERATED_FOR)
            .exportFormat(UPDATED_EXPORT_FORMAT)
            .totalBookings(UPDATED_TOTAL_BOOKINGS)
            .totalDuties(UPDATED_TOTAL_DUTIES)
            .totalCompletedDuties(UPDATED_TOTAL_COMPLETED_DUTIES)
            .totalDeclinedDuties(UPDATED_TOTAL_DECLINED_DUTIES)
            .totalAbsentDuties(UPDATED_TOTAL_ABSENT_DUTIES)
            .totalPaymentAmount(UPDATED_TOTAL_PAYMENT_AMOUNT)
            .generatedAt(UPDATED_GENERATED_AT)
            .generatedBy(UPDATED_GENERATED_BY)
            .reportData(UPDATED_REPORT_DATA)
            .notes(UPDATED_NOTES);

        restReportSnapshotMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedReportSnapshot.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedReportSnapshot))
            )
            .andExpect(status().isOk());

        // Validate the ReportSnapshot in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertReportSnapshotUpdatableFieldsEquals(partialUpdatedReportSnapshot, getPersistedReportSnapshot(partialUpdatedReportSnapshot));
    }

    @Test
    @Transactional
    void patchNonExistingReportSnapshot() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportSnapshot.setId(longCount.incrementAndGet());

        // Create the ReportSnapshot
        ReportSnapshotDTO reportSnapshotDTO = reportSnapshotMapper.toDto(reportSnapshot);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restReportSnapshotMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, reportSnapshotDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(reportSnapshotDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReportSnapshot in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchReportSnapshot() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportSnapshot.setId(longCount.incrementAndGet());

        // Create the ReportSnapshot
        ReportSnapshotDTO reportSnapshotDTO = reportSnapshotMapper.toDto(reportSnapshot);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReportSnapshotMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(reportSnapshotDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReportSnapshot in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamReportSnapshot() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportSnapshot.setId(longCount.incrementAndGet());

        // Create the ReportSnapshot
        ReportSnapshotDTO reportSnapshotDTO = reportSnapshotMapper.toDto(reportSnapshot);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReportSnapshotMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(reportSnapshotDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ReportSnapshot in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteReportSnapshot() throws Exception {
        // Initialize the database
        insertedReportSnapshot = reportSnapshotRepository.saveAndFlush(reportSnapshot);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the reportSnapshot
        restReportSnapshotMockMvc
            .perform(delete(ENTITY_API_URL_ID, reportSnapshot.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return reportSnapshotRepository.count();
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

    protected ReportSnapshot getPersistedReportSnapshot(ReportSnapshot reportSnapshot) {
        return reportSnapshotRepository.findById(reportSnapshot.getId()).orElseThrow();
    }

    protected void assertPersistedReportSnapshotToMatchAllProperties(ReportSnapshot expectedReportSnapshot) {
        assertReportSnapshotAllPropertiesEquals(expectedReportSnapshot, getPersistedReportSnapshot(expectedReportSnapshot));
    }

    protected void assertPersistedReportSnapshotToMatchUpdatableProperties(ReportSnapshot expectedReportSnapshot) {
        assertReportSnapshotAllUpdatablePropertiesEquals(expectedReportSnapshot, getPersistedReportSnapshot(expectedReportSnapshot));
    }
}
