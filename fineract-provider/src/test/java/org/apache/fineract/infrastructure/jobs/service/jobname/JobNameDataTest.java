package org.apache.fineract.infrastructure.jobs.service.jobname;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JobNameDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JobNameData obj = new JobNameData();
        assertNotNull(obj);
    }
}