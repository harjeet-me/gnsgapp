package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class NotificationTemplateCriteriaTest {

    @Test
    void newNotificationTemplateCriteriaHasAllFiltersNullTest() {
        var notificationTemplateCriteria = new NotificationTemplateCriteria();
        assertThat(notificationTemplateCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void notificationTemplateCriteriaFluentMethodsCreatesFiltersTest() {
        var notificationTemplateCriteria = new NotificationTemplateCriteria();

        setAllFilters(notificationTemplateCriteria);

        assertThat(notificationTemplateCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void notificationTemplateCriteriaCopyCreatesNullFilterTest() {
        var notificationTemplateCriteria = new NotificationTemplateCriteria();
        var copy = notificationTemplateCriteria.copy();

        assertThat(notificationTemplateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(notificationTemplateCriteria)
        );
    }

    @Test
    void notificationTemplateCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var notificationTemplateCriteria = new NotificationTemplateCriteria();
        setAllFilters(notificationTemplateCriteria);

        var copy = notificationTemplateCriteria.copy();

        assertThat(notificationTemplateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(notificationTemplateCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var notificationTemplateCriteria = new NotificationTemplateCriteria();

        assertThat(notificationTemplateCriteria).hasToString("NotificationTemplateCriteria{}");
    }

    private static void setAllFilters(NotificationTemplateCriteria notificationTemplateCriteria) {
        notificationTemplateCriteria.id();
        notificationTemplateCriteria.templateCode();
        notificationTemplateCriteria.templateName();
        notificationTemplateCriteria.channel();
        notificationTemplateCriteria.subjectTemplate();
        notificationTemplateCriteria.language();
        notificationTemplateCriteria.active();
        notificationTemplateCriteria.createdDate();
        notificationTemplateCriteria.createdBy();
        notificationTemplateCriteria.distinct();
    }

    private static Condition<NotificationTemplateCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getTemplateCode()) &&
                condition.apply(criteria.getTemplateName()) &&
                condition.apply(criteria.getChannel()) &&
                condition.apply(criteria.getSubjectTemplate()) &&
                condition.apply(criteria.getLanguage()) &&
                condition.apply(criteria.getActive()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<NotificationTemplateCriteria> copyFiltersAre(
        NotificationTemplateCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getTemplateCode(), copy.getTemplateCode()) &&
                condition.apply(criteria.getTemplateName(), copy.getTemplateName()) &&
                condition.apply(criteria.getChannel(), copy.getChannel()) &&
                condition.apply(criteria.getSubjectTemplate(), copy.getSubjectTemplate()) &&
                condition.apply(criteria.getLanguage(), copy.getLanguage()) &&
                condition.apply(criteria.getActive(), copy.getActive()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
