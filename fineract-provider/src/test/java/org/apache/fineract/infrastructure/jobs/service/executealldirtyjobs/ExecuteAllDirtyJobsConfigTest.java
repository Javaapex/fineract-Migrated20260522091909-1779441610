package org.apache.fineract.infrastructure.jobs.service.executealldirtyjobs;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExecuteAllDirtyJobsConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExecuteAllDirtyJobsConfig obj = new ExecuteAllDirtyJobsConfig();
        assertNotNull(obj);
    }
}