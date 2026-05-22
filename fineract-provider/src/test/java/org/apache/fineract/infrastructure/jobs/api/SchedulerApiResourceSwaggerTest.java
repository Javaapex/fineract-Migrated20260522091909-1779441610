package org.apache.fineract.infrastructure.jobs.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SchedulerApiResourceSwaggerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SchedulerApiResourceSwagger obj = new SchedulerApiResourceSwagger();
        assertNotNull(obj);
    }
}