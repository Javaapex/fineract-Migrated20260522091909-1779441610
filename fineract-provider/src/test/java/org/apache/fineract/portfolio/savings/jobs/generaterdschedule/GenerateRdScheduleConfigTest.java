package org.apache.fineract.portfolio.savings.jobs.generaterdschedule;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GenerateRdScheduleConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GenerateRdScheduleConfig obj = new GenerateRdScheduleConfig();
        assertNotNull(obj);
    }
}