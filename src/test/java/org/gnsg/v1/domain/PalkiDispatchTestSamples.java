package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class PalkiDispatchTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static PalkiDispatch getPalkiDispatchSample1() {
        return new PalkiDispatch()
            .id(1L)
            .dispatchNo("dispatchNo1")
            .requesterName("requesterName1")
            .phone("phone1")
            .transportType("transportType1")
            .vehicleNo("vehicleNo1")
            .driverName("driverName1")
            .driverPhone("driverPhone1")
            .dispatchedBy("dispatchedBy1")
            .receivedBy("receivedBy1")
            .returnedReceivedBy("returnedReceivedBy1")
            .rumaleCount(1)
            .createdBy("createdBy1");
    }

    public static PalkiDispatch getPalkiDispatchSample2() {
        return new PalkiDispatch()
            .id(2L)
            .dispatchNo("dispatchNo2")
            .requesterName("requesterName2")
            .phone("phone2")
            .transportType("transportType2")
            .vehicleNo("vehicleNo2")
            .driverName("driverName2")
            .driverPhone("driverPhone2")
            .dispatchedBy("dispatchedBy2")
            .receivedBy("receivedBy2")
            .returnedReceivedBy("returnedReceivedBy2")
            .rumaleCount(2)
            .createdBy("createdBy2");
    }

    public static PalkiDispatch getPalkiDispatchRandomSampleGenerator() {
        return new PalkiDispatch()
            .id(longCount.incrementAndGet())
            .dispatchNo(UUID.randomUUID().toString())
            .requesterName(UUID.randomUUID().toString())
            .phone(UUID.randomUUID().toString())
            .transportType(UUID.randomUUID().toString())
            .vehicleNo(UUID.randomUUID().toString())
            .driverName(UUID.randomUUID().toString())
            .driverPhone(UUID.randomUUID().toString())
            .dispatchedBy(UUID.randomUUID().toString())
            .receivedBy(UUID.randomUUID().toString())
            .returnedReceivedBy(UUID.randomUUID().toString())
            .rumaleCount(intCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString());
    }
}
