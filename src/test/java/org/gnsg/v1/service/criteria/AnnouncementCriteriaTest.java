package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class AnnouncementCriteriaTest {

    @Test
    void newAnnouncementCriteriaHasAllFiltersNullTest() {
        var announcementCriteria = new AnnouncementCriteria();
        assertThat(announcementCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void announcementCriteriaFluentMethodsCreatesFiltersTest() {
        var announcementCriteria = new AnnouncementCriteria();

        setAllFilters(announcementCriteria);

        assertThat(announcementCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void announcementCriteriaCopyCreatesNullFilterTest() {
        var announcementCriteria = new AnnouncementCriteria();
        var copy = announcementCriteria.copy();

        assertThat(announcementCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(announcementCriteria)
        );
    }

    @Test
    void announcementCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var announcementCriteria = new AnnouncementCriteria();
        setAllFilters(announcementCriteria);

        var copy = announcementCriteria.copy();

        assertThat(announcementCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(announcementCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var announcementCriteria = new AnnouncementCriteria();

        assertThat(announcementCriteria).hasToString("AnnouncementCriteria{}");
    }

    private static void setAllFilters(AnnouncementCriteria announcementCriteria) {
        announcementCriteria.id();
        announcementCriteria.title();
        announcementCriteria.language();
        announcementCriteria.announcementDate();
        announcementCriteria.publishAt();
        announcementCriteria.expireAt();
        announcementCriteria.channel();
        announcementCriteria.status();
        announcementCriteria.referenceType();
        announcementCriteria.referenceNo();
        announcementCriteria.createdDate();
        announcementCriteria.createdBy();
        announcementCriteria.distinct();
    }

    private static Condition<AnnouncementCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getTitle()) &&
                condition.apply(criteria.getLanguage()) &&
                condition.apply(criteria.getAnnouncementDate()) &&
                condition.apply(criteria.getPublishAt()) &&
                condition.apply(criteria.getExpireAt()) &&
                condition.apply(criteria.getChannel()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getReferenceType()) &&
                condition.apply(criteria.getReferenceNo()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<AnnouncementCriteria> copyFiltersAre(
        AnnouncementCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getTitle(), copy.getTitle()) &&
                condition.apply(criteria.getLanguage(), copy.getLanguage()) &&
                condition.apply(criteria.getAnnouncementDate(), copy.getAnnouncementDate()) &&
                condition.apply(criteria.getPublishAt(), copy.getPublishAt()) &&
                condition.apply(criteria.getExpireAt(), copy.getExpireAt()) &&
                condition.apply(criteria.getChannel(), copy.getChannel()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getReferenceType(), copy.getReferenceType()) &&
                condition.apply(criteria.getReferenceNo(), copy.getReferenceNo()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
