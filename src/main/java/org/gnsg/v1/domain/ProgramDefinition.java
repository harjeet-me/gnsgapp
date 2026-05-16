package org.gnsg.v1.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import org.gnsg.v1.domain.enumeration.BookingCategory;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A ProgramDefinition.
 */
@Entity
@Table(name = "program_definition")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProgramDefinition implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false)
    private BookingCategory category;

    @NotNull
    @Size(max = 150)
    @Column(name = "name_english", length = 150, nullable = false)
    private String nameEnglish;

    @Size(max = 150)
    @Column(name = "name_punjabi", length = 150)
    private String namePunjabi;

    @Column(name = "default_duration_minutes")
    private Integer defaultDurationMinutes;

    @DecimalMin(value = "0")
    @Column(name = "default_rate", precision = 21, scale = 2)
    private BigDecimal defaultRate;

    @Column(name = "active")
    private Boolean active;

    @Lob
    @Column(name = "notes")
    private String notes;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProgramDefinition id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BookingCategory getCategory() {
        return this.category;
    }

    public ProgramDefinition category(BookingCategory category) {
        this.setCategory(category);
        return this;
    }

    public void setCategory(BookingCategory category) {
        this.category = category;
    }

    public String getNameEnglish() {
        return this.nameEnglish;
    }

    public ProgramDefinition nameEnglish(String nameEnglish) {
        this.setNameEnglish(nameEnglish);
        return this;
    }

    public void setNameEnglish(String nameEnglish) {
        this.nameEnglish = nameEnglish;
    }

    public String getNamePunjabi() {
        return this.namePunjabi;
    }

    public ProgramDefinition namePunjabi(String namePunjabi) {
        this.setNamePunjabi(namePunjabi);
        return this;
    }

    public void setNamePunjabi(String namePunjabi) {
        this.namePunjabi = namePunjabi;
    }

    public Integer getDefaultDurationMinutes() {
        return this.defaultDurationMinutes;
    }

    public ProgramDefinition defaultDurationMinutes(Integer defaultDurationMinutes) {
        this.setDefaultDurationMinutes(defaultDurationMinutes);
        return this;
    }

    public void setDefaultDurationMinutes(Integer defaultDurationMinutes) {
        this.defaultDurationMinutes = defaultDurationMinutes;
    }

    public BigDecimal getDefaultRate() {
        return this.defaultRate;
    }

    public ProgramDefinition defaultRate(BigDecimal defaultRate) {
        this.setDefaultRate(defaultRate);
        return this;
    }

    public void setDefaultRate(BigDecimal defaultRate) {
        this.defaultRate = defaultRate;
    }

    public Boolean getActive() {
        return this.active;
    }

    public ProgramDefinition active(Boolean active) {
        this.setActive(active);
        return this;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public String getNotes() {
        return this.notes;
    }

    public ProgramDefinition notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProgramDefinition)) {
            return false;
        }
        return getId() != null && getId().equals(((ProgramDefinition) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProgramDefinition{" +
            "id=" + getId() +
            ", category='" + getCategory() + "'" +
            ", nameEnglish='" + getNameEnglish() + "'" +
            ", namePunjabi='" + getNamePunjabi() + "'" +
            ", defaultDurationMinutes=" + getDefaultDurationMinutes() +
            ", defaultRate=" + getDefaultRate() +
            ", active='" + getActive() + "'" +
            ", notes='" + getNotes() + "'" +
            "}";
    }
}
