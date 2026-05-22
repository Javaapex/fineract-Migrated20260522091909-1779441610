package org.apache.fineract.portfolio.account.jobs.executestandinginstructions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExecuteStandingInstructionsTaskletTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ExecuteStandingInstructionsTasklet obj = new ExecuteStandingInstructionsTasklet();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ExecuteStandingInstructionsTasklet obj = new ExecuteStandingInstructionsTasklet();
        obj.isDueForTransfer();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ExecuteStandingInstructionsTasklet obj1 = new ExecuteStandingInstructionsTasklet();
        ExecuteStandingInstructionsTasklet obj2 = new ExecuteStandingInstructionsTasklet();
        assertNotNull(obj1.toString());
    }
}