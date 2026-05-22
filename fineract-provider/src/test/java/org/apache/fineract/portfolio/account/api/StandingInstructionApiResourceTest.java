package org.apache.fineract.portfolio.account.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StandingInstructionApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StandingInstructionApiResource obj = new StandingInstructionApiResource();
        assertNotNull(obj);
    }
}