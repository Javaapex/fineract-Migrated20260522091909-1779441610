package org.apache.fineract.portfolio.charge.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargePaymentModeTest {

    @Test
    @DisplayName("Test ChargePaymentMode enum values")
    void testValues() throws Exception {
        ChargePaymentMode[] vals = ChargePaymentMode.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ChargePaymentMode v : vals) {
            assertEquals(v, ChargePaymentMode.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ChargePaymentMode v : ChargePaymentMode.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (ChargePaymentMode v : ChargePaymentMode.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test validValues")
    void test_validValues() throws Exception {
        for (ChargePaymentMode v : ChargePaymentMode.values()) {
            assertNotNull(v.validValues());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (ChargePaymentMode v : ChargePaymentMode.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isPaymentModeAccountTransfer")
    void test_isPaymentModeAccountTransfer() throws Exception {
        for (ChargePaymentMode v : ChargePaymentMode.values()) {
            assertNotNull(v.isPaymentModeAccountTransfer());
        }
    }
}