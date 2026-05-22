package org.apache.fineract.portfolio.charge.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeAppliesToTest {

    @Test
    @DisplayName("Test ChargeAppliesTo enum values")
    void testValues() throws Exception {
        ChargeAppliesTo[] vals = ChargeAppliesTo.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ChargeAppliesTo v : vals) {
            assertEquals(v, ChargeAppliesTo.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ChargeAppliesTo v : ChargeAppliesTo.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (ChargeAppliesTo v : ChargeAppliesTo.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (ChargeAppliesTo v : ChargeAppliesTo.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isLoanCharge")
    void test_isLoanCharge() throws Exception {
        for (ChargeAppliesTo v : ChargeAppliesTo.values()) {
            assertNotNull(v.isLoanCharge());
        }
    }

    @Test
    @DisplayName("Test isSavingsCharge")
    void test_isSavingsCharge() throws Exception {
        for (ChargeAppliesTo v : ChargeAppliesTo.values()) {
            assertNotNull(v.isSavingsCharge());
        }
    }
}