package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.LocationTestSamples.*;
import static org.gnsg.v1.domain.ProgramDefinitionTestSamples.*;
import static org.gnsg.v1.domain.RecurringProgramTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RecurringProgramTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(RecurringProgram.class);
        RecurringProgram recurringProgram1 = getRecurringProgramSample1();
        RecurringProgram recurringProgram2 = new RecurringProgram();
        assertThat(recurringProgram1).isNotEqualTo(recurringProgram2);

        recurringProgram2.setId(recurringProgram1.getId());
        assertThat(recurringProgram1).isEqualTo(recurringProgram2);

        recurringProgram2 = getRecurringProgramSample2();
        assertThat(recurringProgram1).isNotEqualTo(recurringProgram2);
    }

    @Test
    void programDefinitionTest() {
        RecurringProgram recurringProgram = getRecurringProgramRandomSampleGenerator();
        ProgramDefinition programDefinitionBack = getProgramDefinitionRandomSampleGenerator();

        recurringProgram.setProgramDefinition(programDefinitionBack);
        assertThat(recurringProgram.getProgramDefinition()).isEqualTo(programDefinitionBack);

        recurringProgram.programDefinition(null);
        assertThat(recurringProgram.getProgramDefinition()).isNull();
    }

    @Test
    void locationTest() {
        RecurringProgram recurringProgram = getRecurringProgramRandomSampleGenerator();
        Location locationBack = getLocationRandomSampleGenerator();

        recurringProgram.setLocation(locationBack);
        assertThat(recurringProgram.getLocation()).isEqualTo(locationBack);

        recurringProgram.location(null);
        assertThat(recurringProgram.getLocation()).isNull();
    }
}
