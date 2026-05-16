package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class MediaArchiveCriteriaTest {

    @Test
    void newMediaArchiveCriteriaHasAllFiltersNullTest() {
        var mediaArchiveCriteria = new MediaArchiveCriteria();
        assertThat(mediaArchiveCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void mediaArchiveCriteriaFluentMethodsCreatesFiltersTest() {
        var mediaArchiveCriteria = new MediaArchiveCriteria();

        setAllFilters(mediaArchiveCriteria);

        assertThat(mediaArchiveCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void mediaArchiveCriteriaCopyCreatesNullFilterTest() {
        var mediaArchiveCriteria = new MediaArchiveCriteria();
        var copy = mediaArchiveCriteria.copy();

        assertThat(mediaArchiveCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(mediaArchiveCriteria)
        );
    }

    @Test
    void mediaArchiveCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var mediaArchiveCriteria = new MediaArchiveCriteria();
        setAllFilters(mediaArchiveCriteria);

        var copy = mediaArchiveCriteria.copy();

        assertThat(mediaArchiveCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(mediaArchiveCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var mediaArchiveCriteria = new MediaArchiveCriteria();

        assertThat(mediaArchiveCriteria).hasToString("MediaArchiveCriteria{}");
    }

    private static void setAllFilters(MediaArchiveCriteria mediaArchiveCriteria) {
        mediaArchiveCriteria.id();
        mediaArchiveCriteria.title();
        mediaArchiveCriteria.uploadableMediaType();
        mediaArchiveCriteria.mediaDate();
        mediaArchiveCriteria.referenceType();
        mediaArchiveCriteria.referenceNo();
        mediaArchiveCriteria.fileUrl();
        mediaArchiveCriteria.thumbnailUrl();
        mediaArchiveCriteria.speakerOrJathaName();
        mediaArchiveCriteria.tags();
        mediaArchiveCriteria.published();
        mediaArchiveCriteria.createdDate();
        mediaArchiveCriteria.createdBy();
        mediaArchiveCriteria.distinct();
    }

    private static Condition<MediaArchiveCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getTitle()) &&
                condition.apply(criteria.getUploadableMediaType()) &&
                condition.apply(criteria.getMediaDate()) &&
                condition.apply(criteria.getReferenceType()) &&
                condition.apply(criteria.getReferenceNo()) &&
                condition.apply(criteria.getFileUrl()) &&
                condition.apply(criteria.getThumbnailUrl()) &&
                condition.apply(criteria.getSpeakerOrJathaName()) &&
                condition.apply(criteria.getTags()) &&
                condition.apply(criteria.getPublished()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<MediaArchiveCriteria> copyFiltersAre(
        MediaArchiveCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getTitle(), copy.getTitle()) &&
                condition.apply(criteria.getUploadableMediaType(), copy.getUploadableMediaType()) &&
                condition.apply(criteria.getMediaDate(), copy.getMediaDate()) &&
                condition.apply(criteria.getReferenceType(), copy.getReferenceType()) &&
                condition.apply(criteria.getReferenceNo(), copy.getReferenceNo()) &&
                condition.apply(criteria.getFileUrl(), copy.getFileUrl()) &&
                condition.apply(criteria.getThumbnailUrl(), copy.getThumbnailUrl()) &&
                condition.apply(criteria.getSpeakerOrJathaName(), copy.getSpeakerOrJathaName()) &&
                condition.apply(criteria.getTags(), copy.getTags()) &&
                condition.apply(criteria.getPublished(), copy.getPublished()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
