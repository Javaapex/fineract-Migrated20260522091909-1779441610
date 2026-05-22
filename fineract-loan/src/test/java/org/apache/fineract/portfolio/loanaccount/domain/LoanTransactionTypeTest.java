package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTransactionTypeTest {

    @Test
    @DisplayName("Test LoanTransactionType enum values")
    void testValues() throws Exception {
        LoanTransactionType[] vals = LoanTransactionType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanTransactionType v : vals) {
            assertEquals(v, LoanTransactionType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (LoanTransactionType v : LoanTransactionType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (LoanTransactionType v : LoanTransactionType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (LoanTransactionType v : LoanTransactionType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isDisbursement")
    void test_isDisbursement() throws Exception {
        for (LoanTransactionType v : LoanTransactionType.values()) {
            assertNotNull(v.isDisbursement());
        }
    }

    @Test
    @DisplayName("Test isRepaymentAtDisbursement")
    void test_isRepaymentAtDisbursement() throws Exception {
        for (LoanTransactionType v : LoanTransactionType.values()) {
            assertNotNull(v.isRepaymentAtDisbursement());
        }
    }
}