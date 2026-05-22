package org.apache.fineract.cob.workingcapitalloan.businessstep;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BreachScheduleBusinessStepTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        BreachScheduleBusinessStep obj = new BreachScheduleBusinessStep();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        BreachScheduleBusinessStep obj = new BreachScheduleBusinessStep();
        obj.getEnumStyledName();  // should not throw
        obj.getHumanReadableName();  // should not throw
    }
}