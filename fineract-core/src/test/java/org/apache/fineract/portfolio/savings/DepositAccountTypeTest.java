package org.apache.fineract.portfolio.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountTypeTest {

    @Test
    @DisplayName("Test DepositAccountType enum values")
    void testValues() throws Exception {
        DepositAccountType[] vals = DepositAccountType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (DepositAccountType v : vals) {
            assertEquals(v, DepositAccountType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (DepositAccountType v : DepositAccountType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (DepositAccountType v : DepositAccountType.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test resourceName")
    void test_resourceName() throws Exception {
        for (DepositAccountType v : DepositAccountType.values()) {
            assertNotNull(v.resourceName());
        }
    }
}