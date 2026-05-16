package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.BookingCategory;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.ProgramDefinition} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.ProgramDefinitionResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /program-definitions?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProgramDefinitionCriteria implements Serializable, Criteria {

    /**
     * Class for filtering BookingCategory
     */
    public static class BookingCategoryFilter extends Filter<BookingCategory> {

        public BookingCategoryFilter() {}

        public BookingCategoryFilter(BookingCategoryFilter filter) {
            super(filter);
        }

        @Override
        public BookingCategoryFilter copy() {
            return new BookingCategoryFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private BookingCategoryFilter category;

    private StringFilter nameEnglish;

    private StringFilter namePunjabi;

    private IntegerFilter defaultDurationMinutes;

    private BigDecimalFilter defaultRate;

    private BooleanFilter active;

    private Boolean distinct;

    public ProgramDefinitionCriteria() {}

    public ProgramDefinitionCriteria(ProgramDefinitionCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.category = other.optionalCategory().map(BookingCategoryFilter::copy).orElse(null);
        this.nameEnglish = other.optionalNameEnglish().map(StringFilter::copy).orElse(null);
        this.namePunjabi = other.optionalNamePunjabi().map(StringFilter::copy).orElse(null);
        this.defaultDurationMinutes = other.optionalDefaultDurationMinutes().map(IntegerFilter::copy).orElse(null);
        this.defaultRate = other.optionalDefaultRate().map(BigDecimalFilter::copy).orElse(null);
        this.active = other.optionalActive().map(BooleanFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProgramDefinitionCriteria copy() {
        return new ProgramDefinitionCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public BookingCategoryFilter getCategory() {
        return category;
    }

    public Optional<BookingCategoryFilter> optionalCategory() {
        return Optional.ofNullable(category);
    }

    public BookingCategoryFilter category() {
        if (category == null) {
            setCategory(new BookingCategoryFilter());
        }
        return category;
    }

    public void setCategory(BookingCategoryFilter category) {
        this.category = category;
    }

    public StringFilter getNameEnglish() {
        return nameEnglish;
    }

    public Optional<StringFilter> optionalNameEnglish() {
        return Optional.ofNullable(nameEnglish);
    }

    public StringFilter nameEnglish() {
        if (nameEnglish == null) {
            setNameEnglish(new StringFilter());
        }
        return nameEnglish;
    }

    public void setNameEnglish(StringFilter nameEnglish) {
        this.nameEnglish = nameEnglish;
    }

    public StringFilter getNamePunjabi() {
        return namePunjabi;
    }

    public Optional<StringFilter> optionalNamePunjabi() {
        return Optional.ofNullable(namePunjabi);
    }

    public StringFilter namePunjabi() {
        if (namePunjabi == null) {
            setNamePunjabi(new StringFilter());
        }
        return namePunjabi;
    }

    public void setNamePunjabi(StringFilter namePunjabi) {
        this.namePunjabi = namePunjabi;
    }

    public IntegerFilter getDefaultDurationMinutes() {
        return defaultDurationMinutes;
    }

    public Optional<IntegerFilter> optionalDefaultDurationMinutes() {
        return Optional.ofNullable(defaultDurationMinutes);
    }

    public IntegerFilter defaultDurationMinutes() {
        if (defaultDurationMinutes == null) {
            setDefaultDurationMinutes(new IntegerFilter());
        }
        return defaultDurationMinutes;
    }

    public void setDefaultDurationMinutes(IntegerFilter defaultDurationMinutes) {
        this.defaultDurationMinutes = defaultDurationMinutes;
    }

    public BigDecimalFilter getDefaultRate() {
        return defaultRate;
    }

    public Optional<BigDecimalFilter> optionalDefaultRate() {
        return Optional.ofNullable(defaultRate);
    }

    public BigDecimalFilter defaultRate() {
        if (defaultRate == null) {
            setDefaultRate(new BigDecimalFilter());
        }
        return defaultRate;
    }

    public void setDefaultRate(BigDecimalFilter defaultRate) {
        this.defaultRate = defaultRate;
    }

    public BooleanFilter getActive() {
        return active;
    }

    public Optional<BooleanFilter> optionalActive() {
        return Optional.ofNullable(active);
    }

    public BooleanFilter active() {
        if (active == null) {
            setActive(new BooleanFilter());
        }
        return active;
    }

    public void setActive(BooleanFilter active) {
        this.active = active;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final ProgramDefinitionCriteria that = (ProgramDefinitionCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(category, that.category) &&
            Objects.equals(nameEnglish, that.nameEnglish) &&
            Objects.equals(namePunjabi, that.namePunjabi) &&
            Objects.equals(defaultDurationMinutes, that.defaultDurationMinutes) &&
            Objects.equals(defaultRate, that.defaultRate) &&
            Objects.equals(active, that.active) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, category, nameEnglish, namePunjabi, defaultDurationMinutes, defaultRate, active, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProgramDefinitionCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalCategory().map(f -> "category=" + f + ", ").orElse("") +
            optionalNameEnglish().map(f -> "nameEnglish=" + f + ", ").orElse("") +
            optionalNamePunjabi().map(f -> "namePunjabi=" + f + ", ").orElse("") +
            optionalDefaultDurationMinutes().map(f -> "defaultDurationMinutes=" + f + ", ").orElse("") +
            optionalDefaultRate().map(f -> "defaultRate=" + f + ", ").orElse("") +
            optionalActive().map(f -> "active=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
