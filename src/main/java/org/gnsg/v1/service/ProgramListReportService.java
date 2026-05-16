package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.ProgramListReport;
import org.gnsg.v1.repository.ProgramListReportRepository;
import org.gnsg.v1.service.dto.ProgramListReportDTO;
import org.gnsg.v1.service.mapper.ProgramListReportMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.ProgramListReport}.
 */
@Service
@Transactional
public class ProgramListReportService {

    private static final Logger LOG = LoggerFactory.getLogger(ProgramListReportService.class);

    private final ProgramListReportRepository programListReportRepository;

    private final ProgramListReportMapper programListReportMapper;

    public ProgramListReportService(
        ProgramListReportRepository programListReportRepository,
        ProgramListReportMapper programListReportMapper
    ) {
        this.programListReportRepository = programListReportRepository;
        this.programListReportMapper = programListReportMapper;
    }

    /**
     * Save a programListReport.
     *
     * @param programListReportDTO the entity to save.
     * @return the persisted entity.
     */
    public ProgramListReportDTO save(ProgramListReportDTO programListReportDTO) {
        LOG.debug("Request to save ProgramListReport : {}", programListReportDTO);
        ProgramListReport programListReport = programListReportMapper.toEntity(programListReportDTO);
        programListReport = programListReportRepository.save(programListReport);
        return programListReportMapper.toDto(programListReport);
    }

    /**
     * Update a programListReport.
     *
     * @param programListReportDTO the entity to save.
     * @return the persisted entity.
     */
    public ProgramListReportDTO update(ProgramListReportDTO programListReportDTO) {
        LOG.debug("Request to update ProgramListReport : {}", programListReportDTO);
        ProgramListReport programListReport = programListReportMapper.toEntity(programListReportDTO);
        programListReport = programListReportRepository.save(programListReport);
        return programListReportMapper.toDto(programListReport);
    }

    /**
     * Partially update a programListReport.
     *
     * @param programListReportDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<ProgramListReportDTO> partialUpdate(ProgramListReportDTO programListReportDTO) {
        LOG.debug("Request to partially update ProgramListReport : {}", programListReportDTO);

        return programListReportRepository
            .findById(programListReportDTO.getId())
            .map(existingProgramListReport -> {
                programListReportMapper.partialUpdate(existingProgramListReport, programListReportDTO);

                return existingProgramListReport;
            })
            .map(programListReportRepository::save)
            .map(programListReportMapper::toDto);
    }

    /**
     * Get one programListReport by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ProgramListReportDTO> findOne(Long id) {
        LOG.debug("Request to get ProgramListReport : {}", id);
        return programListReportRepository.findById(id).map(programListReportMapper::toDto);
    }

    /**
     * Delete the programListReport by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete ProgramListReport : {}", id);
        programListReportRepository.deleteById(id);
    }
}
