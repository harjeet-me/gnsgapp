package org.gnsg.v1.service.mapper;

import org.gnsg.v1.domain.DonationReceipt;
import org.gnsg.v1.service.dto.DonationReceiptDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DonationReceipt} and its DTO {@link DonationReceiptDTO}.
 */
@Mapper(componentModel = "spring")
public interface DonationReceiptMapper extends EntityMapper<DonationReceiptDTO, DonationReceipt> {}
