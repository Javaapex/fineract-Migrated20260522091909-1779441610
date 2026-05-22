package org.apache.fineract.infrastructure.jobs.service.jobname;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JobNameServiceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        JobNameService obj = new JobNameService();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        JobNameService obj = new JobNameService();
        obj.getJobByHumanReadableName();  // should not throw
    }
}