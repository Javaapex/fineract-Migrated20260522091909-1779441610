package org.apache.fineract.infrastructure.jobs.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RunningJobWithCustomParametersTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RunningJobWithCustomParameters obj = new RunningJobWithCustomParameters();
        assertNotNull(obj);
    }
}