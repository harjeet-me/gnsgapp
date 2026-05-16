package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.ProgramListReport;
import org.gnsg.v1.service.dto.ProgramListReportDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProgramListReport} and its DTO {@link ProgramListReportDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProgramListReportMapper extends EntityMapper<ProgramListReportDTO, ProgramListReport> {}
