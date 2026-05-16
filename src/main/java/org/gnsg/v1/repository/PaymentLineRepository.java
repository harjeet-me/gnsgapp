package org.gnsg.v1.repository;

import java.util.List;
import java.util.Optional;
import org.gnsg.v1.domain.PaymentLine;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the PaymentLine entity.
 */
@Repository
public interface PaymentLineRepository extends JpaRepository<PaymentLine, Long>, JpaSpecificationExecutor<PaymentLine> {
    default Optional<PaymentLine> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<PaymentLine> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<PaymentLine> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select paymentLine from PaymentLine paymentLine left join fetch paymentLine.paymentBatch left join fetch paymentLine.granthi",
        countQuery = "select count(paymentLine) from PaymentLine paymentLine"
    )
    Page<PaymentLine> findAllWithToOneRelationships(Pageable pageable);

    @Query("select paymentLine from PaymentLine paymentLine left join fetch paymentLine.paymentBatch left join fetch paymentLine.granthi")
    List<PaymentLine> findAllWithToOneRelationships();

    @Query(
        "select paymentLine from PaymentLine paymentLine left join fetch paymentLine.paymentBatch left join fetch paymentLine.granthi where paymentLine.id =:id"
    )
    Optional<PaymentLine> findOneWithToOneRelationships(@Param("id") Long id);
}
