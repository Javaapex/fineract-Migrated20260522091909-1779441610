package org.apache.fineract.infrastructure.jobs.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SchedulerApiResourceTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SchedulerApiResource obj = new SchedulerApiResource(null, null, null, null);
        assertNotNull(obj);
    }
}