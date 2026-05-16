package org.gnsg.v1.config;

import java.time.Duration;
import org.ehcache.config.builders.*;
import org.ehcache.jsr107.Eh107Configuration;
import org.hibernate.cache.jcache.ConfigSettings;
import org.springframework.boot.cache.autoconfigure.JCacheManagerCustomizer;
import org.springframework.boot.hibernate.autoconfigure.HibernatePropertiesCustomizer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tech.jhipster.config.JHipsterProperties;

@Configuration
@EnableCaching
public class CacheConfiguration {

    private final javax.cache.configuration.Configuration<Object, Object> jcacheConfiguration;

    public CacheConfiguration(JHipsterProperties jHipsterProperties) {
        var ehcache = jHipsterProperties.getCache().getEhcache();

        jcacheConfiguration = Eh107Configuration.fromEhcacheCacheConfiguration(
            CacheConfigurationBuilder.newCacheConfigurationBuilder(
                Object.class,
                Object.class,
                ResourcePoolsBuilder.heap(ehcache.getMaxEntries())
            )
                .withExpiry(ExpiryPolicyBuilder.timeToLiveExpiration(Duration.ofSeconds(ehcache.getTimeToLiveSeconds())))
                .build()
        );
    }

    @Bean
    public HibernatePropertiesCustomizer hibernatePropertiesCustomizer(javax.cache.CacheManager cacheManager) {
        return hibernateProperties -> hibernateProperties.put(ConfigSettings.CACHE_MANAGER, cacheManager);
    }

    @Bean
    public JCacheManagerCustomizer cacheManagerCustomizer() {
        return cm -> {
            createCache(cm, org.gnsg.v1.repository.UserRepository.USERS_BY_LOGIN_CACHE);
            createCache(cm, org.gnsg.v1.repository.UserRepository.USERS_BY_EMAIL_CACHE);
            createCache(cm, org.gnsg.v1.domain.User.class.getName());
            createCache(cm, org.gnsg.v1.domain.Authority.class.getName());
            createCache(cm, org.gnsg.v1.domain.User.class.getName() + ".authorities");
            createCache(cm, org.gnsg.v1.domain.GranthiSingh.class.getName());
            createCache(cm, org.gnsg.v1.domain.ProgramDefinition.class.getName());
            createCache(cm, org.gnsg.v1.domain.Location.class.getName());
            createCache(cm, org.gnsg.v1.domain.Booking.class.getName());
            createCache(cm, org.gnsg.v1.domain.AnandKarajBooking.class.getName());
            createCache(cm, org.gnsg.v1.domain.RosterDuty.class.getName());
            createCache(cm, org.gnsg.v1.domain.PaymentBatch.class.getName());
            createCache(cm, org.gnsg.v1.domain.PaymentLine.class.getName());
            createCache(cm, org.gnsg.v1.domain.DutyAttendance.class.getName());
            createCache(cm, org.gnsg.v1.domain.AutomationJobLog.class.getName());
            createCache(cm, org.gnsg.v1.domain.ReportSnapshot.class.getName());
            createCache(cm, org.gnsg.v1.domain.ProgramListReport.class.getName());
            createCache(cm, org.gnsg.v1.domain.AuditEvent.class.getName());
            createCache(cm, org.gnsg.v1.domain.GranthiPortalPreference.class.getName());
            createCache(cm, org.gnsg.v1.domain.DonationReceipt.class.getName());
            createCache(cm, org.gnsg.v1.domain.RecurringProgram.class.getName());
            createCache(cm, org.gnsg.v1.domain.VolunteerDuty.class.getName());
            createCache(cm, org.gnsg.v1.domain.NotificationTemplate.class.getName());
            createCache(cm, org.gnsg.v1.domain.TaskChecklist.class.getName());
            createCache(cm, org.gnsg.v1.domain.MediaArchive.class.getName());
            createCache(cm, org.gnsg.v1.domain.PalkiDispatch.class.getName());
            createCache(cm, org.gnsg.v1.domain.Announcement.class.getName());
            createCache(cm, org.gnsg.v1.domain.Attachment.class.getName());
            createCache(cm, org.gnsg.v1.domain.ActivityLog.class.getName());
            createCache(cm, org.gnsg.v1.domain.MessageLog.class.getName());
            // jhipster-needle-ehcache-add-entry JHipster will add cache entries here
        };
    }

    private void createCache(javax.cache.CacheManager cm, String cacheName) {
        javax.cache.Cache<Object, Object> cache = cm.getCache(cacheName);
        if (cache != null) {
            cache.clear();
        } else {
            cm.createCache(cacheName, jcacheConfiguration);
        }
    }
}
