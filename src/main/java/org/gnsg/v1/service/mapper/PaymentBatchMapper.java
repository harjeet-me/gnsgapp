package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.PaymentBatch;
import org.gnsg.v1.service.dto.PaymentBatchDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link PaymentBatch} and its DTO {@link PaymentBatchDTO}.
 */
@Mapper(componentModel = "spring")
public interface PaymentBatchMapper extends EntityMapper<PaymentBatchDTO, PaymentBatch> {}
