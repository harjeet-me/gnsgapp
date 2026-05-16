package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.ProgramDefinitionTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProgramDefinitionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProgramDefinition.class);
        ProgramDefinition programDefinition1 = getProgramDefinitionSample1();
        ProgramDefinition programDefinition2 = new ProgramDefinition();
        assertThat(programDefinition1).isNotEqualTo(programDefinition2);

        programDefinition2.setId(programDefinition1.getId());
        assertThat(programDefinition1).isEqualTo(programDefinition2);

        programDefinition2 = getProgramDefinitionSample2();
        assertThat(programDefinition1).isNotEqualTo(programDefinition2);
    }
}
