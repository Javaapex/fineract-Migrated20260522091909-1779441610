package org.apache.fineract.portfolio.account.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StandingInstructionDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        StandingInstructionDataValidator obj = new StandingInstructionDataValidator(null, null);
        assertNotNull(obj);
    }
}