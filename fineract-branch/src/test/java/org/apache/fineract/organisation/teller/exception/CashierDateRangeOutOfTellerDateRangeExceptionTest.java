package org.apache.fineract.organisation.teller.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CashierDateRangeOutOfTellerDateRangeExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CashierDateRangeOutOfTellerDateRangeException obj = new CashierDateRangeOutOfTellerDateRangeException();
        assertNotNull(obj);
    }
}