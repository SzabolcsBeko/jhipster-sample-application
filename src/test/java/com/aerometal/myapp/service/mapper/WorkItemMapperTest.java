package com.aerometal.myapp.service.mapper;

import static com.aerometal.myapp.domain.WorkItemAsserts.*;
import static com.aerometal.myapp.domain.WorkItemTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WorkItemMapperTest {

    private WorkItemMapper workItemMapper;

    @BeforeEach
    void setUp() {
        workItemMapper = new WorkItemMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getWorkItemSample1();
        var actual = workItemMapper.toEntity(workItemMapper.toDto(expected));
        assertWorkItemAllPropertiesEquals(expected, actual);
    }
}
