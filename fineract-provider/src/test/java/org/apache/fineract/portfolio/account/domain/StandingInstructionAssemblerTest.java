package org.apache.fineract.portfolio.account.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StandingInstructionAssemblerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        StandingInstructionAssembler obj = new StandingInstructionAssembler(null);
        assertNotNull(obj);
    }
}