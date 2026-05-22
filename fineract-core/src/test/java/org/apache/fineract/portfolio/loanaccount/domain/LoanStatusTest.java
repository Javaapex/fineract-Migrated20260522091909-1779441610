package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanStatusTest {

    @Test
    @DisplayName("Test LoanStatus enum values")
    void testValues() throws Exception {
        LoanStatus[] vals = LoanStatus.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanStatus v : vals) {
            assertEquals(v, LoanStatus.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (LoanStatus v : LoanStatus.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test hasStateOf")
    void test_hasStateOf() throws Exception {
        for (LoanStatus v : LoanStatus.values()) {
            assertNotNull(v.hasStateOf());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (LoanStatus v : LoanStatus.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (LoanStatus v : LoanStatus.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isSubmittedAndPendingApproval")
    void test_isSubmittedAndPendingApproval() throws Exception {
        for (LoanStatus v : LoanStatus.values()) {
            assertNotNull(v.isSubmittedAndPendingApproval());
        }
    }
}