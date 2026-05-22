package org.apache.fineract.portfolio.account.data.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StandingInstructionUpdatesRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StandingInstructionUpdatesRequest obj = new StandingInstructionUpdatesRequest();
        assertNotNull(obj);
    }
}