package org.gnsg.v1.repository;

import org.gnsg.v1.domain.GranthiSingh;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the GranthiSingh entity.
 */
@SuppressWarnings("unused")
@Repository
public interface GranthiSinghRepository extends JpaRepository<GranthiSingh, Long>, JpaSpecificationExecutor<GranthiSingh> {}
