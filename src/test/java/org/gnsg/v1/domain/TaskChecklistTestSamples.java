package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TaskChecklistTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static TaskChecklist getTaskChecklistSample1() {
        return new TaskChecklist()
            .id(1L)
            .referenceType("referenceType1")
            .referenceNo("referenceNo1")
            .taskName("taskName1")
            .taskCategory("taskCategory1")
            .dueTime("dueTime1")
            .assignedTo("assignedTo1")
            .completedBy("completedBy1")
            .createdBy("createdBy1");
    }

    public static TaskChecklist getTaskChecklistSample2() {
        return new TaskChecklist()
            .id(2L)
            .referenceType("referenceType2")
            .referenceNo("referenceNo2")
            .taskName("taskName2")
            .taskCategory("taskCategory2")
            .dueTime("dueTime2")
            .assignedTo("assignedTo2")
            .completedBy("completedBy2")
            .createdBy("createdBy2");
    }

    public static TaskChecklist getTaskChecklistRandomSampleGenerator() {
        return new TaskChecklist()
            .id(longCount.incrementAndGet())
            .referenceType(UUID.randomUUID().toString())
            .referenceNo(UUID.randomUUID().toString())
            .taskName(UUID.randomUUID().toString())
            .taskCategory(UUID.randomUUID().toString())
            .dueTime(UUID.randomUUID().toString())
            .assignedTo(UUID.randomUUID().toString())
            .completedBy(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString());
    }
}
