package org.apache.fineract.infrastructure.jobs.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JobParametersDTOTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JobParametersDTO obj = new JobParametersDTO();
        assertNotNull(obj);
    }
}