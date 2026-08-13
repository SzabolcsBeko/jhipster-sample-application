package com.aerometal.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.aerometal.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class WorkItemDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkItemDTO.class);
        WorkItemDTO workItemDTO1 = new WorkItemDTO();
        workItemDTO1.setId(1L);
        WorkItemDTO workItemDTO2 = new WorkItemDTO();
        assertThat(workItemDTO1).isNotEqualTo(workItemDTO2);
        workItemDTO2.setId(workItemDTO1.getId());
        assertThat(workItemDTO1).isEqualTo(workItemDTO2);
        workItemDTO2.setId(2L);
        assertThat(workItemDTO1).isNotEqualTo(workItemDTO2);
        workItemDTO1.setId(null);
        assertThat(workItemDTO1).isNotEqualTo(workItemDTO2);
    }
}
