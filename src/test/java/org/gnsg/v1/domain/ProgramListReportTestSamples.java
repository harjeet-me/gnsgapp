package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ProgramListReportTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static ProgramListReport getProgramListReportSample1() {
        return new ProgramListReport()
            .id(1L)
            .reportName("reportName1")
            .generatedBy("generatedBy1")
            .totalPrograms(1)
            .totalAnandKaraj(1)
            .totalFuneral(1)
            .totalAkhandPath(1)
            .totalSehajPath(1)
            .includedCategories("includedCategories1")
            .includedLocations("includedLocations1")
            .includedGranthis("includedGranthis1");
    }

    public static ProgramListReport getProgramListReportSample2() {
        return new ProgramListReport()
            .id(2L)
            .reportName("reportName2")
            .generatedBy("generatedBy2")
            .totalPrograms(2)
            .totalAnandKaraj(2)
            .totalFuneral(2)
            .totalAkhandPath(2)
            .totalSehajPath(2)
            .includedCategories("includedCategories2")
            .includedLocations("includedLocations2")
            .includedGranthis("includedGranthis2");
    }

    public static ProgramListReport getProgramListReportRandomSampleGenerator() {
        return new ProgramListReport()
            .id(longCount.incrementAndGet())
            .reportName(UUID.randomUUID().toString())
            .generatedBy(UUID.randomUUID().toString())
            .totalPrograms(intCount.incrementAndGet())
            .totalAnandKaraj(intCount.incrementAndGet())
            .totalFuneral(intCount.incrementAndGet())
            .totalAkhandPath(intCount.incrementAndGet())
            .totalSehajPath(intCount.incrementAndGet())
            .includedCategories(UUID.randomUUID().toString())
            .includedLocations(UUID.randomUUID().toString())
            .includedGranthis(UUID.randomUUID().toString());
    }
}
