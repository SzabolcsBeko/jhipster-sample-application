package com.aerometal.myapp.domain;

import static com.aerometal.myapp.domain.ProjectTestSamples.*;
import static com.aerometal.myapp.domain.WorkItemTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.aerometal.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ProjectTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Project.class);
        Project project1 = getProjectSample1();
        Project project2 = new Project();
        assertThat(project1).isNotEqualTo(project2);

        project2.setId(project1.getId());
        assertThat(project1).isEqualTo(project2);

        project2 = getProjectSample2();
        assertThat(project1).isNotEqualTo(project2);
    }

    @Test
    void workItemTest() {
        Project project = getProjectRandomSampleGenerator();
        WorkItem workItemBack = getWorkItemRandomSampleGenerator();

        project.addWorkItem(workItemBack);
        assertThat(project.getWorkItems()).containsOnly(workItemBack);
        assertThat(workItemBack.getProject()).isEqualTo(project);

        project.removeWorkItem(workItemBack);
        assertThat(project.getWorkItems()).doesNotContain(workItemBack);
        assertThat(workItemBack.getProject()).isNull();

        project.workItems(new HashSet<>(Set.of(workItemBack)));
        assertThat(project.getWorkItems()).containsOnly(workItemBack);
        assertThat(workItemBack.getProject()).isEqualTo(project);

        project.setWorkItems(new HashSet<>());
        assertThat(project.getWorkItems()).doesNotContain(workItemBack);
        assertThat(workItemBack.getProject()).isNull();
    }
}
