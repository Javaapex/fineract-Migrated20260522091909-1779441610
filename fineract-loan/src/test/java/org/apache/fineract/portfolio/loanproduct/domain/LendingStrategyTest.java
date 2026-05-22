package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LendingStrategyTest {

    @Test
    @DisplayName("Test LendingStrategy enum values")
    void testValues() throws Exception {
        LendingStrategy[] vals = LendingStrategy.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LendingStrategy v : vals) {
            assertEquals(v, LendingStrategy.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (LendingStrategy v : LendingStrategy.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getMinValue")
    void test_getMinValue() throws Exception {
        for (LendingStrategy v : LendingStrategy.values()) {
            assertNotNull(v.getMinValue());
        }
    }

    @Test
    @DisplayName("Test getMaxValue")
    void test_getMaxValue() throws Exception {
        for (LendingStrategy v : LendingStrategy.values()) {
            assertNotNull(v.getMaxValue());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (LendingStrategy v : LendingStrategy.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test getId")
    void test_getId() throws Exception {
        for (LendingStrategy v : LendingStrategy.values()) {
            assertNotNull(v.getId());
        }
    }
}