package org.apache.fineract.portfolio.account.data.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StandingInstructionCreationRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StandingInstructionCreationRequest obj = new StandingInstructionCreationRequest();
        assertNotNull(obj);
    }
}