package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanSubStatusTest {

    @Test
    @DisplayName("Test LoanSubStatus enum values")
    void testValues() throws Exception {
        LoanSubStatus[] vals = LoanSubStatus.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanSubStatus v : vals) {
            assertEquals(v, LoanSubStatus.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (LoanSubStatus v : LoanSubStatus.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test hasStateOf")
    void test_hasStateOf() throws Exception {
        for (LoanSubStatus v : LoanSubStatus.values()) {
            assertNotNull(v.hasStateOf());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (LoanSubStatus v : LoanSubStatus.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (LoanSubStatus v : LoanSubStatus.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isForeclosed")
    void test_isForeclosed() throws Exception {
        for (LoanSubStatus v : LoanSubStatus.values()) {
            assertNotNull(v.isForeclosed());
        }
    }
}