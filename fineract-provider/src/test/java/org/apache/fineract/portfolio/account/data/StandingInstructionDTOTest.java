package org.apache.fineract.portfolio.account.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StandingInstructionDTOTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        StandingInstructionDTO obj = new StandingInstructionDTO(null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getTransferType();
    }
}