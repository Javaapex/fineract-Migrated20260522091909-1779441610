package org.apache.fineract.portfolio.account.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StandingInstructionHistoryApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StandingInstructionHistoryApiResource obj = new StandingInstructionHistoryApiResource();
        assertNotNull(obj);
    }
}