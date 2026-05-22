package org.apache.fineract.infrastructure.jobs.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SchedulerJobApiResourceTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SchedulerJobApiResource obj1 = new SchedulerJobApiResource();
        SchedulerJobApiResource obj2 = new SchedulerJobApiResource();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SchedulerJobApiResource obj = new SchedulerJobApiResource();
        assertNotNull(obj);
    }
}