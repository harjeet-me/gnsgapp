package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.TaskChecklistTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TaskChecklistTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TaskChecklist.class);
        TaskChecklist taskChecklist1 = getTaskChecklistSample1();
        TaskChecklist taskChecklist2 = new TaskChecklist();
        assertThat(taskChecklist1).isNotEqualTo(taskChecklist2);

        taskChecklist2.setId(taskChecklist1.getId());
        assertThat(taskChecklist1).isEqualTo(taskChecklist2);

        taskChecklist2 = getTaskChecklistSample2();
        assertThat(taskChecklist1).isNotEqualTo(taskChecklist2);
    }
}
