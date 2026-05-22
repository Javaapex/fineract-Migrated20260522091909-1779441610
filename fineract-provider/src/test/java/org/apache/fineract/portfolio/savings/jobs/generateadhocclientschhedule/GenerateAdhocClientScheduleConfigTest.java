package org.apache.fineract.portfolio.savings.jobs.generateadhocclientschhedule;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GenerateAdhocClientScheduleConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GenerateAdhocClientScheduleConfig obj = new GenerateAdhocClientScheduleConfig();
        assertNotNull(obj);
    }
}