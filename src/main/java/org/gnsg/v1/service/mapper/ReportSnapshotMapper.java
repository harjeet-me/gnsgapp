package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.ReportSnapshot;
import org.gnsg.v1.service.dto.ReportSnapshotDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ReportSnapshot} and its DTO {@link ReportSnapshotDTO}.
 */
@Mapper(componentModel = "spring")
public interface ReportSnapshotMapper extends EntityMapper<ReportSnapshotDTO, ReportSnapshot> {}
