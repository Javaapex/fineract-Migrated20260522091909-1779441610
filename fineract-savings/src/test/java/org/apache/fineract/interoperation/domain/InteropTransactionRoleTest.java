package org.apache.fineract.interoperation.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropTransactionRoleTest {

    @Test
    @DisplayName("Test InteropTransactionRole enum values")
    void testValues() throws Exception {
        InteropTransactionRole[] vals = InteropTransactionRole.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (InteropTransactionRole v : vals) {
            assertEquals(v, InteropTransactionRole.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test isWithdraw")
    void test_isWithdraw() throws Exception {
        for (InteropTransactionRole v : InteropTransactionRole.values()) {
            assertNotNull(v.isWithdraw());
        }
    }

    @Test
    @DisplayName("Test getTransactionType")
    void test_getTransactionType() throws Exception {
        for (InteropTransactionRole v : InteropTransactionRole.values()) {
            assertNotNull(v.getTransactionType());
        }
    }
}