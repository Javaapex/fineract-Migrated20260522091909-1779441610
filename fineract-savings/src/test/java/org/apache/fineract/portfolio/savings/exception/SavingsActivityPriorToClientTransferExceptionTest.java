package org.apache.fineract.portfolio.savings.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsActivityPriorToClientTransferExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsActivityPriorToClientTransferException obj = new SavingsActivityPriorToClientTransferException(null, null);
        assertNotNull(obj);
    }
}