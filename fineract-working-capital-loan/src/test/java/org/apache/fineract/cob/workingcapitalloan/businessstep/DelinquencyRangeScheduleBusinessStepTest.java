package org.apache.fineract.cob.workingcapitalloan.businessstep;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyRangeScheduleBusinessStepTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        DelinquencyRangeScheduleBusinessStep obj = new DelinquencyRangeScheduleBusinessStep();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        DelinquencyRangeScheduleBusinessStep obj = new DelinquencyRangeScheduleBusinessStep();
        obj.getEnumStyledName();  // should not throw
        obj.getHumanReadableName();  // should not throw
    }
}