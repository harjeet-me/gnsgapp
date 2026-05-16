package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.ProgramListReportAsserts.*;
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
import org.gnsg.v1.domain.ProgramListReport;
import org.gnsg.v1.domain.enumeration.ExportFormat;
import org.gnsg.v1.domain.enumeration.ReportType;
import org.gnsg.v1.repository.ProgramListReportRepository;
import org.gnsg.v1.service.dto.ProgramListReportDTO;
import org.gnsg.v1.service.mapper.ProgramListReportMapper;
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
 * Integration tests for the {@link ProgramListReportResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ProgramListReportResourceIT {

    private static final String DEFAULT_REPORT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_REPORT_NAME = "BBBBBBBBBB";

    private static final ReportType DEFAULT_REPORT_TYPE = ReportType.DAILY_PROGRAMS;
    private static final ReportType UPDATED_REPORT_TYPE = ReportType.DAILY_PROGRAM_LIST;

    private static final LocalDate DEFAULT_PERIOD_START_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PERIOD_START_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_PERIOD_START_DATE = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_PERIOD_END_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PERIOD_END_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_PERIOD_END_DATE = LocalDate.ofEpochDay(-1L);

    private static final Instant DEFAULT_GENERATED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_GENERATED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_GENERATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_GENERATED_BY = "BBBBBBBBBB";

    private static final ExportFormat DEFAULT_EXPORT_FORMAT = ExportFormat.PDF;
    private static final ExportFormat UPDATED_EXPORT_FORMAT = ExportFormat.EXCEL;

    private static final Integer DEFAULT_TOTAL_PROGRAMS = 0;
    private static final Integer UPDATED_TOTAL_PROGRAMS = 1;
    private static final Integer SMALLER_TOTAL_PROGRAMS = 0 - 1;

    private static final Integer DEFAULT_TOTAL_ANAND_KARAJ = 0;
    private static final Integer UPDATED_TOTAL_ANAND_KARAJ = 1;
    private static final Integer SMALLER_TOTAL_ANAND_KARAJ = 0 - 1;

    private static final Integer DEFAULT_TOTAL_FUNERAL = 0;
    private static final Integer UPDATED_TOTAL_FUNERAL = 1;
    private static final Integer SMALLER_TOTAL_FUNERAL = 0 - 1;

    private static final Integer DEFAULT_TOTAL_AKHAND_PATH = 0;
    private static final Integer UPDATED_TOTAL_AKHAND_PATH = 1;
    private static final Integer SMALLER_TOTAL_AKHAND_PATH = 0 - 1;

    private static final Integer DEFAULT_TOTAL_SEHAJ_PATH = 0;
    private static final Integer UPDATED_TOTAL_SEHAJ_PATH = 1;
    private static final Integer SMALLER_TOTAL_SEHAJ_PATH = 0 - 1;

    private static final String DEFAULT_INCLUDED_CATEGORIES = "AAAAAAAAAA";
    private static final String UPDATED_INCLUDED_CATEGORIES = "BBBBBBBBBB";

    private static final String DEFAULT_INCLUDED_LOCATIONS = "AAAAAAAAAA";
    private static final String UPDATED_INCLUDED_LOCATIONS = "BBBBBBBBBB";

    private static final String DEFAULT_INCLUDED_GRANTHIS = "AAAAAAAAAA";
    private static final String UPDATED_INCLUDED_GRANTHIS = "BBBBBBBBBB";

    private static final String DEFAULT_PRINTABLE_TEXT = "AAAAAAAAAA";
    private static final String UPDATED_PRINTABLE_TEXT = "BBBBBBBBBB";

    private static final String DEFAULT_REPORT_DATA = "AAAAAAAAAA";
    private static final String UPDATED_REPORT_DATA = "BBBBBBBBBB";

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/program-list-reports";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProgramListReportRepository programListReportRepository;

    @Autowired
    private ProgramListReportMapper programListReportMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProgramListReportMockMvc;

    private ProgramListReport programListReport;

    private ProgramListReport insertedProgramListReport;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProgramListReport createEntity() {
        return new ProgramListReport()
            .reportName(DEFAULT_REPORT_NAME)
            .reportType(DEFAULT_REPORT_TYPE)
            .periodStartDate(DEFAULT_PERIOD_START_DATE)
            .periodEndDate(DEFAULT_PERIOD_END_DATE)
            .generatedAt(DEFAULT_GENERATED_AT)
            .generatedBy(DEFAULT_GENERATED_BY)
            .exportFormat(DEFAULT_EXPORT_FORMAT)
            .totalPrograms(DEFAULT_TOTAL_PROGRAMS)
            .totalAnandKaraj(DEFAULT_TOTAL_ANAND_KARAJ)
            .totalFuneral(DEFAULT_TOTAL_FUNERAL)
            .totalAkhandPath(DEFAULT_TOTAL_AKHAND_PATH)
            .totalSehajPath(DEFAULT_TOTAL_SEHAJ_PATH)
            .includedCategories(DEFAULT_INCLUDED_CATEGORIES)
            .includedLocations(DEFAULT_INCLUDED_LOCATIONS)
            .includedGranthis(DEFAULT_INCLUDED_GRANTHIS)
            .printableText(DEFAULT_PRINTABLE_TEXT)
            .reportData(DEFAULT_REPORT_DATA)
            .notes(DEFAULT_NOTES);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProgramListReport createUpdatedEntity() {
        return new ProgramListReport()
            .reportName(UPDATED_REPORT_NAME)
            .reportType(UPDATED_REPORT_TYPE)
            .periodStartDate(UPDATED_PERIOD_START_DATE)
            .periodEndDate(UPDATED_PERIOD_END_DATE)
            .generatedAt(UPDATED_GENERATED_AT)
            .generatedBy(UPDATED_GENERATED_BY)
            .exportFormat(UPDATED_EXPORT_FORMAT)
            .totalPrograms(UPDATED_TOTAL_PROGRAMS)
            .totalAnandKaraj(UPDATED_TOTAL_ANAND_KARAJ)
            .totalFuneral(UPDATED_TOTAL_FUNERAL)
            .totalAkhandPath(UPDATED_TOTAL_AKHAND_PATH)
            .totalSehajPath(UPDATED_TOTAL_SEHAJ_PATH)
            .includedCategories(UPDATED_INCLUDED_CATEGORIES)
            .includedLocations(UPDATED_INCLUDED_LOCATIONS)
            .includedGranthis(UPDATED_INCLUDED_GRANTHIS)
            .printableText(UPDATED_PRINTABLE_TEXT)
            .reportData(UPDATED_REPORT_DATA)
            .notes(UPDATED_NOTES);
    }

    @BeforeEach
    void initTest() {
        programListReport = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedProgramListReport != null) {
            programListReportRepository.delete(insertedProgramListReport);
            insertedProgramListReport = null;
        }
    }

    @Test
    @Transactional
    void createProgramListReport() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProgramListReport
        ProgramListReportDTO programListReportDTO = programListReportMapper.toDto(programListReport);
        var returnedProgramListReportDTO = om.readValue(
            restProgramListReportMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(programListReportDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProgramListReportDTO.class
        );

        // Validate the ProgramListReport in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProgramListReport = programListReportMapper.toEntity(returnedProgramListReportDTO);
        assertProgramListReportUpdatableFieldsEquals(returnedProgramListReport, getPersistedProgramListReport(returnedProgramListReport));

        insertedProgramListReport = returnedProgramListReport;
    }

    @Test
    @Transactional
    void createProgramListReportWithExistingId() throws Exception {
        // Create the ProgramListReport with an existing ID
        programListReport.setId(1L);
        ProgramListReportDTO programListReportDTO = programListReportMapper.toDto(programListReport);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProgramListReportMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(programListReportDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProgramListReport in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkReportNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        programListReport.setReportName(null);

        // Create the ProgramListReport, which fails.
        ProgramListReportDTO programListReportDTO = programListReportMapper.toDto(programListReport);

        restProgramListReportMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(programListReportDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkReportTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        programListReport.setReportType(null);

        // Create the ProgramListReport, which fails.
        ProgramListReportDTO programListReportDTO = programListReportMapper.toDto(programListReport);

        restProgramListReportMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(programListReportDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPeriodStartDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        programListReport.setPeriodStartDate(null);

        // Create the ProgramListReport, which fails.
        ProgramListReportDTO programListReportDTO = programListReportMapper.toDto(programListReport);

        restProgramListReportMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(programListReportDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPeriodEndDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        programListReport.setPeriodEndDate(null);

        // Create the ProgramListReport, which fails.
        ProgramListReportDTO programListReportDTO = programListReportMapper.toDto(programListReport);

        restProgramListReportMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(programListReportDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllProgramListReports() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList
        restProgramListReportMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(programListReport.getId().intValue())))
            .andExpect(jsonPath("$.[*].reportName").value(hasItem(DEFAULT_REPORT_NAME)))
            .andExpect(jsonPath("$.[*].reportType").value(hasItem(DEFAULT_REPORT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].periodStartDate").value(hasItem(DEFAULT_PERIOD_START_DATE.toString())))
            .andExpect(jsonPath("$.[*].periodEndDate").value(hasItem(DEFAULT_PERIOD_END_DATE.toString())))
            .andExpect(jsonPath("$.[*].generatedAt").value(hasItem(DEFAULT_GENERATED_AT.toString())))
            .andExpect(jsonPath("$.[*].generatedBy").value(hasItem(DEFAULT_GENERATED_BY)))
            .andExpect(jsonPath("$.[*].exportFormat").value(hasItem(DEFAULT_EXPORT_FORMAT.toString())))
            .andExpect(jsonPath("$.[*].totalPrograms").value(hasItem(DEFAULT_TOTAL_PROGRAMS)))
            .andExpect(jsonPath("$.[*].totalAnandKaraj").value(hasItem(DEFAULT_TOTAL_ANAND_KARAJ)))
            .andExpect(jsonPath("$.[*].totalFuneral").value(hasItem(DEFAULT_TOTAL_FUNERAL)))
            .andExpect(jsonPath("$.[*].totalAkhandPath").value(hasItem(DEFAULT_TOTAL_AKHAND_PATH)))
            .andExpect(jsonPath("$.[*].totalSehajPath").value(hasItem(DEFAULT_TOTAL_SEHAJ_PATH)))
            .andExpect(jsonPath("$.[*].includedCategories").value(hasItem(DEFAULT_INCLUDED_CATEGORIES)))
            .andExpect(jsonPath("$.[*].includedLocations").value(hasItem(DEFAULT_INCLUDED_LOCATIONS)))
            .andExpect(jsonPath("$.[*].includedGranthis").value(hasItem(DEFAULT_INCLUDED_GRANTHIS)))
            .andExpect(jsonPath("$.[*].printableText").value(hasItem(DEFAULT_PRINTABLE_TEXT)))
            .andExpect(jsonPath("$.[*].reportData").value(hasItem(DEFAULT_REPORT_DATA)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)));
    }

    @Test
    @Transactional
    void getProgramListReport() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get the programListReport
        restProgramListReportMockMvc
            .perform(get(ENTITY_API_URL_ID, programListReport.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(programListReport.getId().intValue()))
            .andExpect(jsonPath("$.reportName").value(DEFAULT_REPORT_NAME))
            .andExpect(jsonPath("$.reportType").value(DEFAULT_REPORT_TYPE.toString()))
            .andExpect(jsonPath("$.periodStartDate").value(DEFAULT_PERIOD_START_DATE.toString()))
            .andExpect(jsonPath("$.periodEndDate").value(DEFAULT_PERIOD_END_DATE.toString()))
            .andExpect(jsonPath("$.generatedAt").value(DEFAULT_GENERATED_AT.toString()))
            .andExpect(jsonPath("$.generatedBy").value(DEFAULT_GENERATED_BY))
            .andExpect(jsonPath("$.exportFormat").value(DEFAULT_EXPORT_FORMAT.toString()))
            .andExpect(jsonPath("$.totalPrograms").value(DEFAULT_TOTAL_PROGRAMS))
            .andExpect(jsonPath("$.totalAnandKaraj").value(DEFAULT_TOTAL_ANAND_KARAJ))
            .andExpect(jsonPath("$.totalFuneral").value(DEFAULT_TOTAL_FUNERAL))
            .andExpect(jsonPath("$.totalAkhandPath").value(DEFAULT_TOTAL_AKHAND_PATH))
            .andExpect(jsonPath("$.totalSehajPath").value(DEFAULT_TOTAL_SEHAJ_PATH))
            .andExpect(jsonPath("$.includedCategories").value(DEFAULT_INCLUDED_CATEGORIES))
            .andExpect(jsonPath("$.includedLocations").value(DEFAULT_INCLUDED_LOCATIONS))
            .andExpect(jsonPath("$.includedGranthis").value(DEFAULT_INCLUDED_GRANTHIS))
            .andExpect(jsonPath("$.printableText").value(DEFAULT_PRINTABLE_TEXT))
            .andExpect(jsonPath("$.reportData").value(DEFAULT_REPORT_DATA))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES));
    }

    @Test
    @Transactional
    void getProgramListReportsByIdFiltering() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        Long id = programListReport.getId();

        defaultProgramListReportFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProgramListReportFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProgramListReportFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProgramListReportsByReportNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where reportName equals to
        defaultProgramListReportFiltering("reportName.equals=" + DEFAULT_REPORT_NAME, "reportName.equals=" + UPDATED_REPORT_NAME);
    }

    @Test
    @Transactional
    void getAllProgramListReportsByReportNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where reportName in
        defaultProgramListReportFiltering(
            "reportName.in=" + DEFAULT_REPORT_NAME + "," + UPDATED_REPORT_NAME,
            "reportName.in=" + UPDATED_REPORT_NAME
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByReportNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where reportName is not null
        defaultProgramListReportFiltering("reportName.specified=true", "reportName.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramListReportsByReportNameContainsSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where reportName contains
        defaultProgramListReportFiltering("reportName.contains=" + DEFAULT_REPORT_NAME, "reportName.contains=" + UPDATED_REPORT_NAME);
    }

    @Test
    @Transactional
    void getAllProgramListReportsByReportNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where reportName does not contain
        defaultProgramListReportFiltering(
            "reportName.doesNotContain=" + UPDATED_REPORT_NAME,
            "reportName.doesNotContain=" + DEFAULT_REPORT_NAME
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByReportTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where reportType equals to
        defaultProgramListReportFiltering("reportType.equals=" + DEFAULT_REPORT_TYPE, "reportType.equals=" + UPDATED_REPORT_TYPE);
    }

    @Test
    @Transactional
    void getAllProgramListReportsByReportTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where reportType in
        defaultProgramListReportFiltering(
            "reportType.in=" + DEFAULT_REPORT_TYPE + "," + UPDATED_REPORT_TYPE,
            "reportType.in=" + UPDATED_REPORT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByReportTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where reportType is not null
        defaultProgramListReportFiltering("reportType.specified=true", "reportType.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramListReportsByPeriodStartDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where periodStartDate equals to
        defaultProgramListReportFiltering(
            "periodStartDate.equals=" + DEFAULT_PERIOD_START_DATE,
            "periodStartDate.equals=" + UPDATED_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByPeriodStartDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where periodStartDate in
        defaultProgramListReportFiltering(
            "periodStartDate.in=" + DEFAULT_PERIOD_START_DATE + "," + UPDATED_PERIOD_START_DATE,
            "periodStartDate.in=" + UPDATED_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByPeriodStartDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where periodStartDate is not null
        defaultProgramListReportFiltering("periodStartDate.specified=true", "periodStartDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramListReportsByPeriodStartDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where periodStartDate is greater than or equal to
        defaultProgramListReportFiltering(
            "periodStartDate.greaterThanOrEqual=" + DEFAULT_PERIOD_START_DATE,
            "periodStartDate.greaterThanOrEqual=" + UPDATED_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByPeriodStartDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where periodStartDate is less than or equal to
        defaultProgramListReportFiltering(
            "periodStartDate.lessThanOrEqual=" + DEFAULT_PERIOD_START_DATE,
            "periodStartDate.lessThanOrEqual=" + SMALLER_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByPeriodStartDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where periodStartDate is less than
        defaultProgramListReportFiltering(
            "periodStartDate.lessThan=" + UPDATED_PERIOD_START_DATE,
            "periodStartDate.lessThan=" + DEFAULT_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByPeriodStartDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where periodStartDate is greater than
        defaultProgramListReportFiltering(
            "periodStartDate.greaterThan=" + SMALLER_PERIOD_START_DATE,
            "periodStartDate.greaterThan=" + DEFAULT_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByPeriodEndDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where periodEndDate equals to
        defaultProgramListReportFiltering(
            "periodEndDate.equals=" + DEFAULT_PERIOD_END_DATE,
            "periodEndDate.equals=" + UPDATED_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByPeriodEndDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where periodEndDate in
        defaultProgramListReportFiltering(
            "periodEndDate.in=" + DEFAULT_PERIOD_END_DATE + "," + UPDATED_PERIOD_END_DATE,
            "periodEndDate.in=" + UPDATED_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByPeriodEndDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where periodEndDate is not null
        defaultProgramListReportFiltering("periodEndDate.specified=true", "periodEndDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramListReportsByPeriodEndDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where periodEndDate is greater than or equal to
        defaultProgramListReportFiltering(
            "periodEndDate.greaterThanOrEqual=" + DEFAULT_PERIOD_END_DATE,
            "periodEndDate.greaterThanOrEqual=" + UPDATED_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByPeriodEndDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where periodEndDate is less than or equal to
        defaultProgramListReportFiltering(
            "periodEndDate.lessThanOrEqual=" + DEFAULT_PERIOD_END_DATE,
            "periodEndDate.lessThanOrEqual=" + SMALLER_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByPeriodEndDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where periodEndDate is less than
        defaultProgramListReportFiltering(
            "periodEndDate.lessThan=" + UPDATED_PERIOD_END_DATE,
            "periodEndDate.lessThan=" + DEFAULT_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByPeriodEndDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where periodEndDate is greater than
        defaultProgramListReportFiltering(
            "periodEndDate.greaterThan=" + SMALLER_PERIOD_END_DATE,
            "periodEndDate.greaterThan=" + DEFAULT_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByGeneratedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where generatedAt equals to
        defaultProgramListReportFiltering("generatedAt.equals=" + DEFAULT_GENERATED_AT, "generatedAt.equals=" + UPDATED_GENERATED_AT);
    }

    @Test
    @Transactional
    void getAllProgramListReportsByGeneratedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where generatedAt in
        defaultProgramListReportFiltering(
            "generatedAt.in=" + DEFAULT_GENERATED_AT + "," + UPDATED_GENERATED_AT,
            "generatedAt.in=" + UPDATED_GENERATED_AT
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByGeneratedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where generatedAt is not null
        defaultProgramListReportFiltering("generatedAt.specified=true", "generatedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramListReportsByGeneratedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where generatedBy equals to
        defaultProgramListReportFiltering("generatedBy.equals=" + DEFAULT_GENERATED_BY, "generatedBy.equals=" + UPDATED_GENERATED_BY);
    }

    @Test
    @Transactional
    void getAllProgramListReportsByGeneratedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where generatedBy in
        defaultProgramListReportFiltering(
            "generatedBy.in=" + DEFAULT_GENERATED_BY + "," + UPDATED_GENERATED_BY,
            "generatedBy.in=" + UPDATED_GENERATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByGeneratedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where generatedBy is not null
        defaultProgramListReportFiltering("generatedBy.specified=true", "generatedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramListReportsByGeneratedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where generatedBy contains
        defaultProgramListReportFiltering("generatedBy.contains=" + DEFAULT_GENERATED_BY, "generatedBy.contains=" + UPDATED_GENERATED_BY);
    }

    @Test
    @Transactional
    void getAllProgramListReportsByGeneratedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where generatedBy does not contain
        defaultProgramListReportFiltering(
            "generatedBy.doesNotContain=" + UPDATED_GENERATED_BY,
            "generatedBy.doesNotContain=" + DEFAULT_GENERATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByExportFormatIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where exportFormat equals to
        defaultProgramListReportFiltering("exportFormat.equals=" + DEFAULT_EXPORT_FORMAT, "exportFormat.equals=" + UPDATED_EXPORT_FORMAT);
    }

    @Test
    @Transactional
    void getAllProgramListReportsByExportFormatIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where exportFormat in
        defaultProgramListReportFiltering(
            "exportFormat.in=" + DEFAULT_EXPORT_FORMAT + "," + UPDATED_EXPORT_FORMAT,
            "exportFormat.in=" + UPDATED_EXPORT_FORMAT
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByExportFormatIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where exportFormat is not null
        defaultProgramListReportFiltering("exportFormat.specified=true", "exportFormat.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalProgramsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalPrograms equals to
        defaultProgramListReportFiltering(
            "totalPrograms.equals=" + DEFAULT_TOTAL_PROGRAMS,
            "totalPrograms.equals=" + UPDATED_TOTAL_PROGRAMS
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalProgramsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalPrograms in
        defaultProgramListReportFiltering(
            "totalPrograms.in=" + DEFAULT_TOTAL_PROGRAMS + "," + UPDATED_TOTAL_PROGRAMS,
            "totalPrograms.in=" + UPDATED_TOTAL_PROGRAMS
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalProgramsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalPrograms is not null
        defaultProgramListReportFiltering("totalPrograms.specified=true", "totalPrograms.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalProgramsIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalPrograms is greater than or equal to
        defaultProgramListReportFiltering(
            "totalPrograms.greaterThanOrEqual=" + DEFAULT_TOTAL_PROGRAMS,
            "totalPrograms.greaterThanOrEqual=" + UPDATED_TOTAL_PROGRAMS
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalProgramsIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalPrograms is less than or equal to
        defaultProgramListReportFiltering(
            "totalPrograms.lessThanOrEqual=" + DEFAULT_TOTAL_PROGRAMS,
            "totalPrograms.lessThanOrEqual=" + SMALLER_TOTAL_PROGRAMS
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalProgramsIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalPrograms is less than
        defaultProgramListReportFiltering(
            "totalPrograms.lessThan=" + UPDATED_TOTAL_PROGRAMS,
            "totalPrograms.lessThan=" + DEFAULT_TOTAL_PROGRAMS
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalProgramsIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalPrograms is greater than
        defaultProgramListReportFiltering(
            "totalPrograms.greaterThan=" + SMALLER_TOTAL_PROGRAMS,
            "totalPrograms.greaterThan=" + DEFAULT_TOTAL_PROGRAMS
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalAnandKarajIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalAnandKaraj equals to
        defaultProgramListReportFiltering(
            "totalAnandKaraj.equals=" + DEFAULT_TOTAL_ANAND_KARAJ,
            "totalAnandKaraj.equals=" + UPDATED_TOTAL_ANAND_KARAJ
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalAnandKarajIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalAnandKaraj in
        defaultProgramListReportFiltering(
            "totalAnandKaraj.in=" + DEFAULT_TOTAL_ANAND_KARAJ + "," + UPDATED_TOTAL_ANAND_KARAJ,
            "totalAnandKaraj.in=" + UPDATED_TOTAL_ANAND_KARAJ
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalAnandKarajIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalAnandKaraj is not null
        defaultProgramListReportFiltering("totalAnandKaraj.specified=true", "totalAnandKaraj.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalAnandKarajIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalAnandKaraj is greater than or equal to
        defaultProgramListReportFiltering(
            "totalAnandKaraj.greaterThanOrEqual=" + DEFAULT_TOTAL_ANAND_KARAJ,
            "totalAnandKaraj.greaterThanOrEqual=" + UPDATED_TOTAL_ANAND_KARAJ
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalAnandKarajIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalAnandKaraj is less than or equal to
        defaultProgramListReportFiltering(
            "totalAnandKaraj.lessThanOrEqual=" + DEFAULT_TOTAL_ANAND_KARAJ,
            "totalAnandKaraj.lessThanOrEqual=" + SMALLER_TOTAL_ANAND_KARAJ
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalAnandKarajIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalAnandKaraj is less than
        defaultProgramListReportFiltering(
            "totalAnandKaraj.lessThan=" + UPDATED_TOTAL_ANAND_KARAJ,
            "totalAnandKaraj.lessThan=" + DEFAULT_TOTAL_ANAND_KARAJ
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalAnandKarajIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalAnandKaraj is greater than
        defaultProgramListReportFiltering(
            "totalAnandKaraj.greaterThan=" + SMALLER_TOTAL_ANAND_KARAJ,
            "totalAnandKaraj.greaterThan=" + DEFAULT_TOTAL_ANAND_KARAJ
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalFuneralIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalFuneral equals to
        defaultProgramListReportFiltering("totalFuneral.equals=" + DEFAULT_TOTAL_FUNERAL, "totalFuneral.equals=" + UPDATED_TOTAL_FUNERAL);
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalFuneralIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalFuneral in
        defaultProgramListReportFiltering(
            "totalFuneral.in=" + DEFAULT_TOTAL_FUNERAL + "," + UPDATED_TOTAL_FUNERAL,
            "totalFuneral.in=" + UPDATED_TOTAL_FUNERAL
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalFuneralIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalFuneral is not null
        defaultProgramListReportFiltering("totalFuneral.specified=true", "totalFuneral.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalFuneralIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalFuneral is greater than or equal to
        defaultProgramListReportFiltering(
            "totalFuneral.greaterThanOrEqual=" + DEFAULT_TOTAL_FUNERAL,
            "totalFuneral.greaterThanOrEqual=" + UPDATED_TOTAL_FUNERAL
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalFuneralIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalFuneral is less than or equal to
        defaultProgramListReportFiltering(
            "totalFuneral.lessThanOrEqual=" + DEFAULT_TOTAL_FUNERAL,
            "totalFuneral.lessThanOrEqual=" + SMALLER_TOTAL_FUNERAL
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalFuneralIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalFuneral is less than
        defaultProgramListReportFiltering(
            "totalFuneral.lessThan=" + UPDATED_TOTAL_FUNERAL,
            "totalFuneral.lessThan=" + DEFAULT_TOTAL_FUNERAL
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalFuneralIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalFuneral is greater than
        defaultProgramListReportFiltering(
            "totalFuneral.greaterThan=" + SMALLER_TOTAL_FUNERAL,
            "totalFuneral.greaterThan=" + DEFAULT_TOTAL_FUNERAL
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalAkhandPathIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalAkhandPath equals to
        defaultProgramListReportFiltering(
            "totalAkhandPath.equals=" + DEFAULT_TOTAL_AKHAND_PATH,
            "totalAkhandPath.equals=" + UPDATED_TOTAL_AKHAND_PATH
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalAkhandPathIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalAkhandPath in
        defaultProgramListReportFiltering(
            "totalAkhandPath.in=" + DEFAULT_TOTAL_AKHAND_PATH + "," + UPDATED_TOTAL_AKHAND_PATH,
            "totalAkhandPath.in=" + UPDATED_TOTAL_AKHAND_PATH
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalAkhandPathIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalAkhandPath is not null
        defaultProgramListReportFiltering("totalAkhandPath.specified=true", "totalAkhandPath.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalAkhandPathIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalAkhandPath is greater than or equal to
        defaultProgramListReportFiltering(
            "totalAkhandPath.greaterThanOrEqual=" + DEFAULT_TOTAL_AKHAND_PATH,
            "totalAkhandPath.greaterThanOrEqual=" + UPDATED_TOTAL_AKHAND_PATH
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalAkhandPathIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalAkhandPath is less than or equal to
        defaultProgramListReportFiltering(
            "totalAkhandPath.lessThanOrEqual=" + DEFAULT_TOTAL_AKHAND_PATH,
            "totalAkhandPath.lessThanOrEqual=" + SMALLER_TOTAL_AKHAND_PATH
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalAkhandPathIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalAkhandPath is less than
        defaultProgramListReportFiltering(
            "totalAkhandPath.lessThan=" + UPDATED_TOTAL_AKHAND_PATH,
            "totalAkhandPath.lessThan=" + DEFAULT_TOTAL_AKHAND_PATH
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalAkhandPathIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalAkhandPath is greater than
        defaultProgramListReportFiltering(
            "totalAkhandPath.greaterThan=" + SMALLER_TOTAL_AKHAND_PATH,
            "totalAkhandPath.greaterThan=" + DEFAULT_TOTAL_AKHAND_PATH
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalSehajPathIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalSehajPath equals to
        defaultProgramListReportFiltering(
            "totalSehajPath.equals=" + DEFAULT_TOTAL_SEHAJ_PATH,
            "totalSehajPath.equals=" + UPDATED_TOTAL_SEHAJ_PATH
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalSehajPathIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalSehajPath in
        defaultProgramListReportFiltering(
            "totalSehajPath.in=" + DEFAULT_TOTAL_SEHAJ_PATH + "," + UPDATED_TOTAL_SEHAJ_PATH,
            "totalSehajPath.in=" + UPDATED_TOTAL_SEHAJ_PATH
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalSehajPathIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalSehajPath is not null
        defaultProgramListReportFiltering("totalSehajPath.specified=true", "totalSehajPath.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalSehajPathIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalSehajPath is greater than or equal to
        defaultProgramListReportFiltering(
            "totalSehajPath.greaterThanOrEqual=" + DEFAULT_TOTAL_SEHAJ_PATH,
            "totalSehajPath.greaterThanOrEqual=" + UPDATED_TOTAL_SEHAJ_PATH
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalSehajPathIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalSehajPath is less than or equal to
        defaultProgramListReportFiltering(
            "totalSehajPath.lessThanOrEqual=" + DEFAULT_TOTAL_SEHAJ_PATH,
            "totalSehajPath.lessThanOrEqual=" + SMALLER_TOTAL_SEHAJ_PATH
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalSehajPathIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalSehajPath is less than
        defaultProgramListReportFiltering(
            "totalSehajPath.lessThan=" + UPDATED_TOTAL_SEHAJ_PATH,
            "totalSehajPath.lessThan=" + DEFAULT_TOTAL_SEHAJ_PATH
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByTotalSehajPathIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where totalSehajPath is greater than
        defaultProgramListReportFiltering(
            "totalSehajPath.greaterThan=" + SMALLER_TOTAL_SEHAJ_PATH,
            "totalSehajPath.greaterThan=" + DEFAULT_TOTAL_SEHAJ_PATH
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByIncludedCategoriesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where includedCategories equals to
        defaultProgramListReportFiltering(
            "includedCategories.equals=" + DEFAULT_INCLUDED_CATEGORIES,
            "includedCategories.equals=" + UPDATED_INCLUDED_CATEGORIES
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByIncludedCategoriesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where includedCategories in
        defaultProgramListReportFiltering(
            "includedCategories.in=" + DEFAULT_INCLUDED_CATEGORIES + "," + UPDATED_INCLUDED_CATEGORIES,
            "includedCategories.in=" + UPDATED_INCLUDED_CATEGORIES
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByIncludedCategoriesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where includedCategories is not null
        defaultProgramListReportFiltering("includedCategories.specified=true", "includedCategories.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramListReportsByIncludedCategoriesContainsSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where includedCategories contains
        defaultProgramListReportFiltering(
            "includedCategories.contains=" + DEFAULT_INCLUDED_CATEGORIES,
            "includedCategories.contains=" + UPDATED_INCLUDED_CATEGORIES
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByIncludedCategoriesNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where includedCategories does not contain
        defaultProgramListReportFiltering(
            "includedCategories.doesNotContain=" + UPDATED_INCLUDED_CATEGORIES,
            "includedCategories.doesNotContain=" + DEFAULT_INCLUDED_CATEGORIES
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByIncludedLocationsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where includedLocations equals to
        defaultProgramListReportFiltering(
            "includedLocations.equals=" + DEFAULT_INCLUDED_LOCATIONS,
            "includedLocations.equals=" + UPDATED_INCLUDED_LOCATIONS
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByIncludedLocationsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where includedLocations in
        defaultProgramListReportFiltering(
            "includedLocations.in=" + DEFAULT_INCLUDED_LOCATIONS + "," + UPDATED_INCLUDED_LOCATIONS,
            "includedLocations.in=" + UPDATED_INCLUDED_LOCATIONS
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByIncludedLocationsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where includedLocations is not null
        defaultProgramListReportFiltering("includedLocations.specified=true", "includedLocations.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramListReportsByIncludedLocationsContainsSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where includedLocations contains
        defaultProgramListReportFiltering(
            "includedLocations.contains=" + DEFAULT_INCLUDED_LOCATIONS,
            "includedLocations.contains=" + UPDATED_INCLUDED_LOCATIONS
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByIncludedLocationsNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where includedLocations does not contain
        defaultProgramListReportFiltering(
            "includedLocations.doesNotContain=" + UPDATED_INCLUDED_LOCATIONS,
            "includedLocations.doesNotContain=" + DEFAULT_INCLUDED_LOCATIONS
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByIncludedGranthisIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where includedGranthis equals to
        defaultProgramListReportFiltering(
            "includedGranthis.equals=" + DEFAULT_INCLUDED_GRANTHIS,
            "includedGranthis.equals=" + UPDATED_INCLUDED_GRANTHIS
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByIncludedGranthisIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where includedGranthis in
        defaultProgramListReportFiltering(
            "includedGranthis.in=" + DEFAULT_INCLUDED_GRANTHIS + "," + UPDATED_INCLUDED_GRANTHIS,
            "includedGranthis.in=" + UPDATED_INCLUDED_GRANTHIS
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByIncludedGranthisIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where includedGranthis is not null
        defaultProgramListReportFiltering("includedGranthis.specified=true", "includedGranthis.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramListReportsByIncludedGranthisContainsSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where includedGranthis contains
        defaultProgramListReportFiltering(
            "includedGranthis.contains=" + DEFAULT_INCLUDED_GRANTHIS,
            "includedGranthis.contains=" + UPDATED_INCLUDED_GRANTHIS
        );
    }

    @Test
    @Transactional
    void getAllProgramListReportsByIncludedGranthisNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        // Get all the programListReportList where includedGranthis does not contain
        defaultProgramListReportFiltering(
            "includedGranthis.doesNotContain=" + UPDATED_INCLUDED_GRANTHIS,
            "includedGranthis.doesNotContain=" + DEFAULT_INCLUDED_GRANTHIS
        );
    }

    private void defaultProgramListReportFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProgramListReportShouldBeFound(shouldBeFound);
        defaultProgramListReportShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProgramListReportShouldBeFound(String filter) throws Exception {
        restProgramListReportMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(programListReport.getId().intValue())))
            .andExpect(jsonPath("$.[*].reportName").value(hasItem(DEFAULT_REPORT_NAME)))
            .andExpect(jsonPath("$.[*].reportType").value(hasItem(DEFAULT_REPORT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].periodStartDate").value(hasItem(DEFAULT_PERIOD_START_DATE.toString())))
            .andExpect(jsonPath("$.[*].periodEndDate").value(hasItem(DEFAULT_PERIOD_END_DATE.toString())))
            .andExpect(jsonPath("$.[*].generatedAt").value(hasItem(DEFAULT_GENERATED_AT.toString())))
            .andExpect(jsonPath("$.[*].generatedBy").value(hasItem(DEFAULT_GENERATED_BY)))
            .andExpect(jsonPath("$.[*].exportFormat").value(hasItem(DEFAULT_EXPORT_FORMAT.toString())))
            .andExpect(jsonPath("$.[*].totalPrograms").value(hasItem(DEFAULT_TOTAL_PROGRAMS)))
            .andExpect(jsonPath("$.[*].totalAnandKaraj").value(hasItem(DEFAULT_TOTAL_ANAND_KARAJ)))
            .andExpect(jsonPath("$.[*].totalFuneral").value(hasItem(DEFAULT_TOTAL_FUNERAL)))
            .andExpect(jsonPath("$.[*].totalAkhandPath").value(hasItem(DEFAULT_TOTAL_AKHAND_PATH)))
            .andExpect(jsonPath("$.[*].totalSehajPath").value(hasItem(DEFAULT_TOTAL_SEHAJ_PATH)))
            .andExpect(jsonPath("$.[*].includedCategories").value(hasItem(DEFAULT_INCLUDED_CATEGORIES)))
            .andExpect(jsonPath("$.[*].includedLocations").value(hasItem(DEFAULT_INCLUDED_LOCATIONS)))
            .andExpect(jsonPath("$.[*].includedGranthis").value(hasItem(DEFAULT_INCLUDED_GRANTHIS)))
            .andExpect(jsonPath("$.[*].printableText").value(hasItem(DEFAULT_PRINTABLE_TEXT)))
            .andExpect(jsonPath("$.[*].reportData").value(hasItem(DEFAULT_REPORT_DATA)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)));

        // Check, that the count call also returns 1
        restProgramListReportMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProgramListReportShouldNotBeFound(String filter) throws Exception {
        restProgramListReportMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProgramListReportMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProgramListReport() throws Exception {
        // Get the programListReport
        restProgramListReportMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProgramListReport() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the programListReport
        ProgramListReport updatedProgramListReport = programListReportRepository.findById(programListReport.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedProgramListReport are not directly saved in db
        em.detach(updatedProgramListReport);
        updatedProgramListReport
            .reportName(UPDATED_REPORT_NAME)
            .reportType(UPDATED_REPORT_TYPE)
            .periodStartDate(UPDATED_PERIOD_START_DATE)
            .periodEndDate(UPDATED_PERIOD_END_DATE)
            .generatedAt(UPDATED_GENERATED_AT)
            .generatedBy(UPDATED_GENERATED_BY)
            .exportFormat(UPDATED_EXPORT_FORMAT)
            .totalPrograms(UPDATED_TOTAL_PROGRAMS)
            .totalAnandKaraj(UPDATED_TOTAL_ANAND_KARAJ)
            .totalFuneral(UPDATED_TOTAL_FUNERAL)
            .totalAkhandPath(UPDATED_TOTAL_AKHAND_PATH)
            .totalSehajPath(UPDATED_TOTAL_SEHAJ_PATH)
            .includedCategories(UPDATED_INCLUDED_CATEGORIES)
            .includedLocations(UPDATED_INCLUDED_LOCATIONS)
            .includedGranthis(UPDATED_INCLUDED_GRANTHIS)
            .printableText(UPDATED_PRINTABLE_TEXT)
            .reportData(UPDATED_REPORT_DATA)
            .notes(UPDATED_NOTES);
        ProgramListReportDTO programListReportDTO = programListReportMapper.toDto(updatedProgramListReport);

        restProgramListReportMockMvc
            .perform(
                put(ENTITY_API_URL_ID, programListReportDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(programListReportDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProgramListReport in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProgramListReportToMatchAllProperties(updatedProgramListReport);
    }

    @Test
    @Transactional
    void putNonExistingProgramListReport() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        programListReport.setId(longCount.incrementAndGet());

        // Create the ProgramListReport
        ProgramListReportDTO programListReportDTO = programListReportMapper.toDto(programListReport);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProgramListReportMockMvc
            .perform(
                put(ENTITY_API_URL_ID, programListReportDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(programListReportDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProgramListReport in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProgramListReport() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        programListReport.setId(longCount.incrementAndGet());

        // Create the ProgramListReport
        ProgramListReportDTO programListReportDTO = programListReportMapper.toDto(programListReport);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProgramListReportMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(programListReportDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProgramListReport in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProgramListReport() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        programListReport.setId(longCount.incrementAndGet());

        // Create the ProgramListReport
        ProgramListReportDTO programListReportDTO = programListReportMapper.toDto(programListReport);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProgramListReportMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(programListReportDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProgramListReport in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProgramListReportWithPatch() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the programListReport using partial update
        ProgramListReport partialUpdatedProgramListReport = new ProgramListReport();
        partialUpdatedProgramListReport.setId(programListReport.getId());

        partialUpdatedProgramListReport
            .generatedBy(UPDATED_GENERATED_BY)
            .exportFormat(UPDATED_EXPORT_FORMAT)
            .includedLocations(UPDATED_INCLUDED_LOCATIONS)
            .reportData(UPDATED_REPORT_DATA)
            .notes(UPDATED_NOTES);

        restProgramListReportMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProgramListReport.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProgramListReport))
            )
            .andExpect(status().isOk());

        // Validate the ProgramListReport in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProgramListReportUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProgramListReport, programListReport),
            getPersistedProgramListReport(programListReport)
        );
    }

    @Test
    @Transactional
    void fullUpdateProgramListReportWithPatch() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the programListReport using partial update
        ProgramListReport partialUpdatedProgramListReport = new ProgramListReport();
        partialUpdatedProgramListReport.setId(programListReport.getId());

        partialUpdatedProgramListReport
            .reportName(UPDATED_REPORT_NAME)
            .reportType(UPDATED_REPORT_TYPE)
            .periodStartDate(UPDATED_PERIOD_START_DATE)
            .periodEndDate(UPDATED_PERIOD_END_DATE)
            .generatedAt(UPDATED_GENERATED_AT)
            .generatedBy(UPDATED_GENERATED_BY)
            .exportFormat(UPDATED_EXPORT_FORMAT)
            .totalPrograms(UPDATED_TOTAL_PROGRAMS)
            .totalAnandKaraj(UPDATED_TOTAL_ANAND_KARAJ)
            .totalFuneral(UPDATED_TOTAL_FUNERAL)
            .totalAkhandPath(UPDATED_TOTAL_AKHAND_PATH)
            .totalSehajPath(UPDATED_TOTAL_SEHAJ_PATH)
            .includedCategories(UPDATED_INCLUDED_CATEGORIES)
            .includedLocations(UPDATED_INCLUDED_LOCATIONS)
            .includedGranthis(UPDATED_INCLUDED_GRANTHIS)
            .printableText(UPDATED_PRINTABLE_TEXT)
            .reportData(UPDATED_REPORT_DATA)
            .notes(UPDATED_NOTES);

        restProgramListReportMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProgramListReport.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProgramListReport))
            )
            .andExpect(status().isOk());

        // Validate the ProgramListReport in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProgramListReportUpdatableFieldsEquals(
            partialUpdatedProgramListReport,
            getPersistedProgramListReport(partialUpdatedProgramListReport)
        );
    }

    @Test
    @Transactional
    void patchNonExistingProgramListReport() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        programListReport.setId(longCount.incrementAndGet());

        // Create the ProgramListReport
        ProgramListReportDTO programListReportDTO = programListReportMapper.toDto(programListReport);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProgramListReportMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, programListReportDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(programListReportDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProgramListReport in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProgramListReport() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        programListReport.setId(longCount.incrementAndGet());

        // Create the ProgramListReport
        ProgramListReportDTO programListReportDTO = programListReportMapper.toDto(programListReport);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProgramListReportMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(programListReportDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProgramListReport in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProgramListReport() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        programListReport.setId(longCount.incrementAndGet());

        // Create the ProgramListReport
        ProgramListReportDTO programListReportDTO = programListReportMapper.toDto(programListReport);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProgramListReportMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(programListReportDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProgramListReport in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProgramListReport() throws Exception {
        // Initialize the database
        insertedProgramListReport = programListReportRepository.saveAndFlush(programListReport);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the programListReport
        restProgramListReportMockMvc
            .perform(delete(ENTITY_API_URL_ID, programListReport.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return programListReportRepository.count();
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

    protected ProgramListReport getPersistedProgramListReport(ProgramListReport programListReport) {
        return programListReportRepository.findById(programListReport.getId()).orElseThrow();
    }

    protected void assertPersistedProgramListReportToMatchAllProperties(ProgramListReport expectedProgramListReport) {
        assertProgramListReportAllPropertiesEquals(expectedProgramListReport, getPersistedProgramListReport(expectedProgramListReport));
    }

    protected void assertPersistedProgramListReportToMatchUpdatableProperties(ProgramListReport expectedProgramListReport) {
        assertProgramListReportAllUpdatablePropertiesEquals(
            expectedProgramListReport,
            getPersistedProgramListReport(expectedProgramListReport)
        );
    }
}
