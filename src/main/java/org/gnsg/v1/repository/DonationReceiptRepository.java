package org.gnsg.v1.repository;

import org.gnsg.v1.domain.DonationReceipt;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DonationReceipt entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DonationReceiptRepository extends JpaRepository<DonationReceipt, Long>, JpaSpecificationExecutor<DonationReceipt> {}
