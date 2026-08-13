package com.aerometal.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class WorkItemTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static WorkItem getWorkItemSample1() {
        return new WorkItem().id(1L).workItemName("workItemName1").workHour(1);
    }

    public static WorkItem getWorkItemSample2() {
        return new WorkItem().id(2L).workItemName("workItemName2").workHour(2);
    }

    public static WorkItem getWorkItemRandomSampleGenerator() {
        return new WorkItem()
            .id(longCount.incrementAndGet())
            .workItemName(UUID.randomUUID().toString())
            .workHour(intCount.incrementAndGet());
    }
}
