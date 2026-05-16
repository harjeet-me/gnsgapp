package org.gnsg.v1.repository;

import org.gnsg.v1.domain.CalendarViewSetting;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the CalendarViewSetting entity.
 */
@SuppressWarnings("unused")
@Repository
public interface CalendarViewSettingRepository
    extends JpaRepository<CalendarViewSetting, Long>, JpaSpecificationExecutor<CalendarViewSetting> {}
