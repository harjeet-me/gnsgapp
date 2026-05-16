package org.gnsg.v1.repository;

import java.util.List;
import java.util.Optional;
import org.gnsg.v1.domain.GranthiPortalPreference;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the GranthiPortalPreference entity.
 */
@Repository
public interface GranthiPortalPreferenceRepository
    extends JpaRepository<GranthiPortalPreference, Long>, JpaSpecificationExecutor<GranthiPortalPreference>
{
    default Optional<GranthiPortalPreference> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<GranthiPortalPreference> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<GranthiPortalPreference> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select granthiPortalPreference from GranthiPortalPreference granthiPortalPreference left join fetch granthiPortalPreference.granthi",
        countQuery = "select count(granthiPortalPreference) from GranthiPortalPreference granthiPortalPreference"
    )
    Page<GranthiPortalPreference> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select granthiPortalPreference from GranthiPortalPreference granthiPortalPreference left join fetch granthiPortalPreference.granthi"
    )
    List<GranthiPortalPreference> findAllWithToOneRelationships();

    @Query(
        "select granthiPortalPreference from GranthiPortalPreference granthiPortalPreference left join fetch granthiPortalPreference.granthi where granthiPortalPreference.id =:id"
    )
    Optional<GranthiPortalPreference> findOneWithToOneRelationships(@Param("id") Long id);
}
