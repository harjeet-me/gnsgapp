package org.gnsg.v1.repository;

import java.util.List;
import java.util.Optional;
import org.gnsg.v1.domain.PalkiDispatch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the PalkiDispatch entity.
 */
@Repository
public interface PalkiDispatchRepository extends JpaRepository<PalkiDispatch, Long>, JpaSpecificationExecutor<PalkiDispatch> {
    default Optional<PalkiDispatch> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<PalkiDispatch> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<PalkiDispatch> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select palkiDispatch from PalkiDispatch palkiDispatch left join fetch palkiDispatch.booking",
        countQuery = "select count(palkiDispatch) from PalkiDispatch palkiDispatch"
    )
    Page<PalkiDispatch> findAllWithToOneRelationships(Pageable pageable);

    @Query("select palkiDispatch from PalkiDispatch palkiDispatch left join fetch palkiDispatch.booking")
    List<PalkiDispatch> findAllWithToOneRelationships();

    @Query("select palkiDispatch from PalkiDispatch palkiDispatch left join fetch palkiDispatch.booking where palkiDispatch.id =:id")
    Optional<PalkiDispatch> findOneWithToOneRelationships(@Param("id") Long id);
}
