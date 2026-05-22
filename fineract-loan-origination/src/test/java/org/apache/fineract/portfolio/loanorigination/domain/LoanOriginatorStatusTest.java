package org.apache.fineract.portfolio.loanorigination.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginatorStatusTest {

    @Test
    @DisplayName("Test LoanOriginatorStatus enum values")
    void testValues() throws Exception {
        LoanOriginatorStatus[] vals = LoanOriginatorStatus.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanOriginatorStatus v : vals) {
            assertEquals(v, LoanOriginatorStatus.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (LoanOriginatorStatus v : LoanOriginatorStatus.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getAllValues")
    void test_getAllValues() throws Exception {
        for (LoanOriginatorStatus v : LoanOriginatorStatus.values()) {
            assertNotNull(v.getAllValues());
        }
    }

    @Test
    @DisplayName("Test fromString")
    void test_fromString() throws Exception {
        for (LoanOriginatorStatus v : LoanOriginatorStatus.values()) {
            assertNotNull(v.fromString());
        }
    }
}