package org.gnsg.v1.repository;

import org.gnsg.v1.domain.MediaArchive;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MediaArchive entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MediaArchiveRepository extends JpaRepository<MediaArchive, Long>, JpaSpecificationExecutor<MediaArchive> {}
