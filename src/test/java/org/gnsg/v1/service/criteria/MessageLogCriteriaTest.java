package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class MessageLogCriteriaTest {

    @Test
    void newMessageLogCriteriaHasAllFiltersNullTest() {
        var messageLogCriteria = new MessageLogCriteria();
        assertThat(messageLogCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void messageLogCriteriaFluentMethodsCreatesFiltersTest() {
        var messageLogCriteria = new MessageLogCriteria();

        setAllFilters(messageLogCriteria);

        assertThat(messageLogCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void messageLogCriteriaCopyCreatesNullFilterTest() {
        var messageLogCriteria = new MessageLogCriteria();
        var copy = messageLogCriteria.copy();

        assertThat(messageLogCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(messageLogCriteria)
        );
    }

    @Test
    void messageLogCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var messageLogCriteria = new MessageLogCriteria();
        setAllFilters(messageLogCriteria);

        var copy = messageLogCriteria.copy();

        assertThat(messageLogCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(messageLogCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var messageLogCriteria = new MessageLogCriteria();

        assertThat(messageLogCriteria).hasToString("MessageLogCriteria{}");
    }

    private static void setAllFilters(MessageLogCriteria messageLogCriteria) {
        messageLogCriteria.id();
        messageLogCriteria.referenceType();
        messageLogCriteria.referenceNo();
        messageLogCriteria.channel();
        messageLogCriteria.recipientName();
        messageLogCriteria.recipientAddress();
        messageLogCriteria.subject();
        messageLogCriteria.status();
        messageLogCriteria.sentAt();
        messageLogCriteria.createdDate();
        messageLogCriteria.createdBy();
        messageLogCriteria.distinct();
    }

    private static Condition<MessageLogCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getReferenceType()) &&
                condition.apply(criteria.getReferenceNo()) &&
                condition.apply(criteria.getChannel()) &&
                condition.apply(criteria.getRecipientName()) &&
                condition.apply(criteria.getRecipientAddress()) &&
                condition.apply(criteria.getSubject()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getSentAt()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<MessageLogCriteria> copyFiltersAre(MessageLogCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getReferenceType(), copy.getReferenceType()) &&
                condition.apply(criteria.getReferenceNo(), copy.getReferenceNo()) &&
                condition.apply(criteria.getChannel(), copy.getChannel()) &&
                condition.apply(criteria.getRecipientName(), copy.getRecipientName()) &&
                condition.apply(criteria.getRecipientAddress(), copy.getRecipientAddress()) &&
                condition.apply(criteria.getSubject(), copy.getSubject()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getSentAt(), copy.getSentAt()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
