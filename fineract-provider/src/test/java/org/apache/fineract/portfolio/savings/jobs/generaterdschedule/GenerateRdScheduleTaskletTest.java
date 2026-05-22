package org.apache.fineract.portfolio.savings.jobs.generaterdschedule;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GenerateRdScheduleTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GenerateRdScheduleTasklet obj = new GenerateRdScheduleTasklet();
        assertNotNull(obj);
    }
}