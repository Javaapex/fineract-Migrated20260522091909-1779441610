package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditAllocationTransactionTypeTest {

    @Test
    @DisplayName("Test CreditAllocationTransactionType enum values")
    void testValues() throws Exception {
        CreditAllocationTransactionType[] vals = CreditAllocationTransactionType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (CreditAllocationTransactionType v : vals) {
            assertEquals(v, CreditAllocationTransactionType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValuesAsEnumOptionDataList")
    void test_getValuesAsEnumOptionDataList() throws Exception {
        for (CreditAllocationTransactionType v : CreditAllocationTransactionType.values()) {
            assertNotNull(v.getValuesAsEnumOptionDataList());
        }
    }
}