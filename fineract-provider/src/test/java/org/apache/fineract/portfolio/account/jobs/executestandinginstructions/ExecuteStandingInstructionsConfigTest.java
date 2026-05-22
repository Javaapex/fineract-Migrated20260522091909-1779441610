package org.apache.fineract.portfolio.account.jobs.executestandinginstructions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExecuteStandingInstructionsConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExecuteStandingInstructionsConfig obj = new ExecuteStandingInstructionsConfig();
        assertNotNull(obj);
    }
}