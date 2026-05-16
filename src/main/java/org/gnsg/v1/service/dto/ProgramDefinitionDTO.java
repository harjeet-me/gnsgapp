package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;
import org.gnsg.v1.domain.enumeration.BookingCategory;

/**
 * A DTO for the {@link org.gnsg.v1.domain.ProgramDefinition} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProgramDefinitionDTO implements Serializable {

    private Long id;

    @NotNull
    private BookingCategory category;

    @NotNull
    @Size(max = 150)
    private String nameEnglish;

    @Size(max = 150)
    private String namePunjabi;

    private Integer defaultDurationMinutes;

    @DecimalMin(value = "0")
    private BigDecimal defaultRate;

    private Boolean active;

    @Lob
    private String notes;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BookingCategory getCategory() {
        return category;
    }

    public void setCategory(BookingCategory category) {
        this.category = category;
    }

    public String getNameEnglish() {
        return nameEnglish;
    }

    public void setNameEnglish(String nameEnglish) {
        this.nameEnglish = nameEnglish;
    }

    public String getNamePunjabi() {
        return namePunjabi;
    }

    public void setNamePunjabi(String namePunjabi) {
        this.namePunjabi = namePunjabi;
    }

    public Integer getDefaultDurationMinutes() {
        return defaultDurationMinutes;
    }

    public void setDefaultDurationMinutes(Integer defaultDurationMinutes) {
        this.defaultDurationMinutes = defaultDurationMinutes;
    }

    public BigDecimal getDefaultRate() {
        return defaultRate;
    }

    public void setDefaultRate(BigDecimal defaultRate) {
        this.defaultRate = defaultRate;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProgramDefinitionDTO)) {
            return false;
        }

        ProgramDefinitionDTO programDefinitionDTO = (ProgramDefinitionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, programDefinitionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProgramDefinitionDTO{" +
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
