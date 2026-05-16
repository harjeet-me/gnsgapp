package org.gnsg.v1.repository;

import org.gnsg.v1.domain.PaymentBatch;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the PaymentBatch entity.
 */
@SuppressWarnings("unused")
@Repository
public interface PaymentBatchRepository extends JpaRepository<PaymentBatch, Long>, JpaSpecificationExecutor<PaymentBatch> {}
