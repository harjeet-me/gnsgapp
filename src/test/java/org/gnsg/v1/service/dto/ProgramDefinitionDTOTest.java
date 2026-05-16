package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProgramDefinitionDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProgramDefinitionDTO.class);
        ProgramDefinitionDTO programDefinitionDTO1 = new ProgramDefinitionDTO();
        programDefinitionDTO1.setId(1L);
        ProgramDefinitionDTO programDefinitionDTO2 = new ProgramDefinitionDTO();
        assertThat(programDefinitionDTO1).isNotEqualTo(programDefinitionDTO2);
        programDefinitionDTO2.setId(programDefinitionDTO1.getId());
        assertThat(programDefinitionDTO1).isEqualTo(programDefinitionDTO2);
        programDefinitionDTO2.setId(2L);
        assertThat(programDefinitionDTO1).isNotEqualTo(programDefinitionDTO2);
        programDefinitionDTO1.setId(null);
        assertThat(programDefinitionDTO1).isNotEqualTo(programDefinitionDTO2);
    }
}
