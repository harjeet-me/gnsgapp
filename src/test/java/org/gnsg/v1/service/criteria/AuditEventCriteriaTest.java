package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class AuditEventCriteriaTest {

    @Test
    void newAuditEventCriteriaHasAllFiltersNullTest() {
        var auditEventCriteria = new AuditEventCriteria();
        assertThat(auditEventCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void auditEventCriteriaFluentMethodsCreatesFiltersTest() {
        var auditEventCriteria = new AuditEventCriteria();

        setAllFilters(auditEventCriteria);

        assertThat(auditEventCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void auditEventCriteriaCopyCreatesNullFilterTest() {
        var auditEventCriteria = new AuditEventCriteria();
        var copy = auditEventCriteria.copy();

        assertThat(auditEventCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(auditEventCriteria)
        );
    }

    @Test
    void auditEventCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var auditEventCriteria = new AuditEventCriteria();
        setAllFilters(auditEventCriteria);

        var copy = auditEventCriteria.copy();

        assertThat(auditEventCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(auditEventCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var auditEventCriteria = new AuditEventCriteria();

        assertThat(auditEventCriteria).hasToString("AuditEventCriteria{}");
    }

    private static void setAllFilters(AuditEventCriteria auditEventCriteria) {
        auditEventCriteria.id();
        auditEventCriteria.entityName();
        auditEventCriteria.entityId();
        auditEventCriteria.action();
        auditEventCriteria.changedBy();
        auditEventCriteria.changedAt();
        auditEventCriteria.ipAddress();
        auditEventCriteria.userAgent();
        auditEventCriteria.distinct();
    }

    private static Condition<AuditEventCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getEntityName()) &&
                condition.apply(criteria.getEntityId()) &&
                condition.apply(criteria.getAction()) &&
                condition.apply(criteria.getChangedBy()) &&
                condition.apply(criteria.getChangedAt()) &&
                condition.apply(criteria.getIpAddress()) &&
                condition.apply(criteria.getUserAgent()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<AuditEventCriteria> copyFiltersAre(AuditEventCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getEntityName(), copy.getEntityName()) &&
                condition.apply(criteria.getEntityId(), copy.getEntityId()) &&
                condition.apply(criteria.getAction(), copy.getAction()) &&
                condition.apply(criteria.getChangedBy(), copy.getChangedBy()) &&
                condition.apply(criteria.getChangedAt(), copy.getChangedAt()) &&
                condition.apply(criteria.getIpAddress(), copy.getIpAddress()) &&
                condition.apply(criteria.getUserAgent(), copy.getUserAgent()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
