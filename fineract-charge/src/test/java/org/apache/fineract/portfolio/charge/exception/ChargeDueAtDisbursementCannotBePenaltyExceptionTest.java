package org.apache.fineract.portfolio.charge.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeDueAtDisbursementCannotBePenaltyExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ChargeDueAtDisbursementCannotBePenaltyException obj = new ChargeDueAtDisbursementCannotBePenaltyException(null);
        assertNotNull(obj);
    }
}