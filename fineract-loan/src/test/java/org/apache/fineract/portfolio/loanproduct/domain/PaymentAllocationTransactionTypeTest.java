package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaymentAllocationTransactionTypeTest {

    @Test
    @DisplayName("Test PaymentAllocationTransactionType enum values")
    void testValues() throws Exception {
        PaymentAllocationTransactionType[] vals = PaymentAllocationTransactionType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (PaymentAllocationTransactionType v : vals) {
            assertEquals(v, PaymentAllocationTransactionType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValuesAsEnumOptionDataList")
    void test_getValuesAsEnumOptionDataList() throws Exception {
        for (PaymentAllocationTransactionType v : PaymentAllocationTransactionType.values()) {
            assertNotNull(v.getValuesAsEnumOptionDataList());
        }
    }

    @Test
    @DisplayName("Test isDefault")
    void test_isDefault() throws Exception {
        for (PaymentAllocationTransactionType v : PaymentAllocationTransactionType.values()) {
            assertNotNull(v.isDefault());
        }
    }
}