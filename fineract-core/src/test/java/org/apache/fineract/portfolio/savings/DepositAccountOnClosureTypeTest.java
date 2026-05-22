package org.apache.fineract.portfolio.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountOnClosureTypeTest {

    @Test
    @DisplayName("Test DepositAccountOnClosureType enum values")
    void testValues() throws Exception {
        DepositAccountOnClosureType[] vals = DepositAccountOnClosureType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (DepositAccountOnClosureType v : vals) {
            assertEquals(v, DepositAccountOnClosureType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (DepositAccountOnClosureType v : DepositAccountOnClosureType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test integerValues")
    void test_integerValues() throws Exception {
        for (DepositAccountOnClosureType v : DepositAccountOnClosureType.values()) {
            assertNotNull(v.integerValues());
        }
    }
}