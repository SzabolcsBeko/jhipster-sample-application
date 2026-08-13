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
    void workitemTest() {
        Project project = getProjectRandomSampleGenerator();
        WorkItem workItemBack = getWorkItemRandomSampleGenerator();

        project.addWorkitem(workItemBack);
        assertThat(project.getWorkitems()).containsOnly(workItemBack);
        assertThat(workItemBack.getProject()).isEqualTo(project);

        project.removeWorkitem(workItemBack);
        assertThat(project.getWorkitems()).doesNotContain(workItemBack);
        assertThat(workItemBack.getProject()).isNull();

        project.workitems(new HashSet<>(Set.of(workItemBack)));
        assertThat(project.getWorkitems()).containsOnly(workItemBack);
        assertThat(workItemBack.getProject()).isEqualTo(project);

        project.setWorkitems(new HashSet<>());
        assertThat(project.getWorkitems()).doesNotContain(workItemBack);
        assertThat(workItemBack.getProject()).isNull();
    }
}
