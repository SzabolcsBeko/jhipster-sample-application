package com.aerometal.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ProjectTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static Project getProjectSample1() {
        return new Project().id(1L).projectName("projectName1").projectStatus("projectStatus1").totalWorkHours(1);
    }

    public static Project getProjectSample2() {
        return new Project().id(2L).projectName("projectName2").projectStatus("projectStatus2").totalWorkHours(2);
    }

    public static Project getProjectRandomSampleGenerator() {
        return new Project()
            .id(longCount.incrementAndGet())
            .projectName(UUID.randomUUID().toString())
            .projectStatus(UUID.randomUUID().toString())
            .totalWorkHours(intCount.incrementAndGet());
    }
}
