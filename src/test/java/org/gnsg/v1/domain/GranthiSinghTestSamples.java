package org.gnsg.v1.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class GranthiSinghTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static GranthiSingh getGranthiSinghSample1() {
        return new GranthiSingh()
            .id(1L)
            .employeeNo("employeeNo1")
            .fullName("fullName1")
            .displayName("displayName1")
            .phone("phone1")
            .email("email1")
            .emergencyContactName("emergencyContactName1")
            .emergencyContactPhone("emergencyContactPhone1")
            .paymentMethod("paymentMethod1")
            .bankOrPaymentNote("bankOrPaymentNote1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static GranthiSingh getGranthiSinghSample2() {
        return new GranthiSingh()
            .id(2L)
            .employeeNo("employeeNo2")
            .fullName("fullName2")
            .displayName("displayName2")
            .phone("phone2")
            .email("email2")
            .emergencyContactName("emergencyContactName2")
            .emergencyContactPhone("emergencyContactPhone2")
            .paymentMethod("paymentMethod2")
            .bankOrPaymentNote("bankOrPaymentNote2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static GranthiSingh getGranthiSinghRandomSampleGenerator() {
        return new GranthiSingh()
            .id(longCount.incrementAndGet())
            .employeeNo(UUID.randomUUID().toString())
            .fullName(UUID.randomUUID().toString())
            .displayName(UUID.randomUUID().toString())
            .phone(UUID.randomUUID().toString())
            .email(UUID.randomUUID().toString())
            .emergencyContactName(UUID.randomUUID().toString())
            .emergencyContactPhone(UUID.randomUUID().toString())
            .paymentMethod(UUID.randomUUID().toString())
            .bankOrPaymentNote(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}
