package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.GranthiSingh;
import org.gnsg.v1.domain.PaymentBatch;
import org.gnsg.v1.domain.PaymentLine;
import org.gnsg.v1.domain.RosterDuty;
import org.gnsg.v1.service.dto.GranthiSinghDTO;
import org.gnsg.v1.service.dto.PaymentBatchDTO;
import org.gnsg.v1.service.dto.PaymentLineDTO;
import org.gnsg.v1.service.dto.RosterDutyDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link PaymentLine} and its DTO {@link PaymentLineDTO}.
 */
@Mapper(componentModel = "spring")
public interface PaymentLineMapper extends EntityMapper<PaymentLineDTO, PaymentLine> {
    @Mapping(target = "paymentBatch", source = "paymentBatch", qualifiedByName = "paymentBatchBatchNo")
    @Mapping(target = "granthi", source = "granthi", qualifiedByName = "granthiSinghFullName")
    @Mapping(target = "rosterDuty", source = "rosterDuty", qualifiedByName = "rosterDutyId")
    PaymentLineDTO toDto(PaymentLine s);

    @Named("paymentBatchBatchNo")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "batchNo", source = "batchNo")
    PaymentBatchDTO toDtoPaymentBatchBatchNo(PaymentBatch paymentBatch);

    @Named("granthiSinghFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    GranthiSinghDTO toDtoGranthiSinghFullName(GranthiSingh granthiSingh);

    @Named("rosterDutyId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    RosterDutyDTO toDtoRosterDutyId(RosterDuty rosterDuty);
}
