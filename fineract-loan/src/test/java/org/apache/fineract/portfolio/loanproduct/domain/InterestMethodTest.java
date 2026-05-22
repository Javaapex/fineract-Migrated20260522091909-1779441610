package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestMethodTest {

    @Test
    @DisplayName("Test InterestMethod enum values")
    void testValues() throws Exception {
        InterestMethod[] vals = InterestMethod.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (InterestMethod v : vals) {
            assertEquals(v, InterestMethod.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (InterestMethod v : InterestMethod.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (InterestMethod v : InterestMethod.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (InterestMethod v : InterestMethod.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isDecliningBalance")
    void test_isDecliningBalance() throws Exception {
        for (InterestMethod v : InterestMethod.values()) {
            assertNotNull(v.isDecliningBalance());
        }
    }

    @Test
    @DisplayName("Test isFlat")
    void test_isFlat() throws Exception {
        for (InterestMethod v : InterestMethod.values()) {
            assertNotNull(v.isFlat());
        }
    }
}