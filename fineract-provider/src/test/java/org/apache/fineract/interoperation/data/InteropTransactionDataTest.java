package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropTransactionDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropTransactionData obj = new InteropTransactionData(1L, "test", "test", null, java.math.BigDecimal.ONE, java.math.BigDecimal.ONE, "test", java.math.BigDecimal.ONE, null, null, "test");
        assertNotNull(obj);
    }
}