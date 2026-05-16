package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TaskChecklistDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TaskChecklistDTO.class);
        TaskChecklistDTO taskChecklistDTO1 = new TaskChecklistDTO();
        taskChecklistDTO1.setId(1L);
        TaskChecklistDTO taskChecklistDTO2 = new TaskChecklistDTO();
        assertThat(taskChecklistDTO1).isNotEqualTo(taskChecklistDTO2);
        taskChecklistDTO2.setId(taskChecklistDTO1.getId());
        assertThat(taskChecklistDTO1).isEqualTo(taskChecklistDTO2);
        taskChecklistDTO2.setId(2L);
        assertThat(taskChecklistDTO1).isNotEqualTo(taskChecklistDTO2);
        taskChecklistDTO1.setId(null);
        assertThat(taskChecklistDTO1).isNotEqualTo(taskChecklistDTO2);
    }
}
