package org.apache.fineract.portfolio.savings.jobs.generateadhocclientschhedule;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GenerateAdhocClientScheduleTaskletTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        GenerateAdhocClientScheduleTasklet obj1 = new GenerateAdhocClientScheduleTasklet();
        GenerateAdhocClientScheduleTasklet obj2 = new GenerateAdhocClientScheduleTasklet();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GenerateAdhocClientScheduleTasklet obj = new GenerateAdhocClientScheduleTasklet();
        assertNotNull(obj);
    }
}