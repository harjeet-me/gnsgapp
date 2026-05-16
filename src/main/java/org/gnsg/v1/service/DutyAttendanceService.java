package org.gnsg.v1.service;

import java.util.Optional;
import org.gnsg.v1.domain.DutyAttendance;
import org.gnsg.v1.repository.DutyAttendanceRepository;
import org.gnsg.v1.service.dto.DutyAttendanceDTO;
import org.gnsg.v1.service.mapper.DutyAttendanceMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.DutyAttendance}.
 */
@Service
@Transactional
public class DutyAttendanceService {

    private static final Logger LOG = LoggerFactory.getLogger(DutyAttendanceService.class);

    private final DutyAttendanceRepository dutyAttendanceRepository;

    private final DutyAttendanceMapper dutyAttendanceMapper;

    public DutyAttendanceService(DutyAttendanceRepository dutyAttendanceRepository, DutyAttendanceMapper dutyAttendanceMapper) {
        this.dutyAttendanceRepository = dutyAttendanceRepository;
        this.dutyAttendanceMapper = dutyAttendanceMapper;
    }

    /**
     * Save a dutyAttendance.
     *
     * @param dutyAttendanceDTO the entity to save.
     * @return the persisted entity.
     */
    public DutyAttendanceDTO save(DutyAttendanceDTO dutyAttendanceDTO) {
        LOG.debug("Request to save DutyAttendance : {}", dutyAttendanceDTO);
        DutyAttendance dutyAttendance = dutyAttendanceMapper.toEntity(dutyAttendanceDTO);
        dutyAttendance = dutyAttendanceRepository.save(dutyAttendance);
        return dutyAttendanceMapper.toDto(dutyAttendance);
    }

    /**
     * Update a dutyAttendance.
     *
     * @param dutyAttendanceDTO the entity to save.
     * @return the persisted entity.
     */
    public DutyAttendanceDTO update(DutyAttendanceDTO dutyAttendanceDTO) {
        LOG.debug("Request to update DutyAttendance : {}", dutyAttendanceDTO);
        DutyAttendance dutyAttendance = dutyAttendanceMapper.toEntity(dutyAttendanceDTO);
        dutyAttendance = dutyAttendanceRepository.save(dutyAttendance);
        return dutyAttendanceMapper.toDto(dutyAttendance);
    }

    /**
     * Partially update a dutyAttendance.
     *
     * @param dutyAttendanceDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<DutyAttendanceDTO> partialUpdate(DutyAttendanceDTO dutyAttendanceDTO) {
        LOG.debug("Request to partially update DutyAttendance : {}", dutyAttendanceDTO);

        return dutyAttendanceRepository
            .findById(dutyAttendanceDTO.getId())
            .map(existingDutyAttendance -> {
                dutyAttendanceMapper.partialUpdate(existingDutyAttendance, dutyAttendanceDTO);

                return existingDutyAttendance;
            })
            .map(dutyAttendanceRepository::save)
            .map(dutyAttendanceMapper::toDto);
    }

    /**
     * Get all the dutyAttendances with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<DutyAttendanceDTO> findAllWithEagerRelationships(Pageable pageable) {
        return dutyAttendanceRepository.findAllWithEagerRelationships(pageable).map(dutyAttendanceMapper::toDto);
    }

    /**
     * Get one dutyAttendance by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<DutyAttendanceDTO> findOne(Long id) {
        LOG.debug("Request to get DutyAttendance : {}", id);
        return dutyAttendanceRepository.findOneWithEagerRelationships(id).map(dutyAttendanceMapper::toDto);
    }

    /**
     * Delete the dutyAttendance by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete DutyAttendance : {}", id);
        dutyAttendanceRepository.deleteById(id);
    }
}
