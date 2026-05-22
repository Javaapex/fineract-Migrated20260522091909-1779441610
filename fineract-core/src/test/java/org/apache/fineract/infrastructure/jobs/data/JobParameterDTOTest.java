package org.apache.fineract.infrastructure.jobs.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JobParameterDTOTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JobParameterDTO obj = new JobParameterDTO();
        assertNotNull(obj);
    }
}