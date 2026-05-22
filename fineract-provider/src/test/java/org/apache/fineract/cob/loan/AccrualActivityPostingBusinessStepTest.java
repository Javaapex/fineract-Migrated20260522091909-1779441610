package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccrualActivityPostingBusinessStepTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        AccrualActivityPostingBusinessStep obj = new AccrualActivityPostingBusinessStep();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        AccrualActivityPostingBusinessStep obj = new AccrualActivityPostingBusinessStep();
        obj.getEnumStyledName();  // should not throw
        obj.getHumanReadableName();  // should not throw
    }
}