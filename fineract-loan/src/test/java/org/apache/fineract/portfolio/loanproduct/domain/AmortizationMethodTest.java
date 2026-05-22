package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AmortizationMethodTest {

    @Test
    @DisplayName("Test AmortizationMethod enum values")
    void testValues() throws Exception {
        AmortizationMethod[] vals = AmortizationMethod.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (AmortizationMethod v : vals) {
            assertEquals(v, AmortizationMethod.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (AmortizationMethod v : AmortizationMethod.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (AmortizationMethod v : AmortizationMethod.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (AmortizationMethod v : AmortizationMethod.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isEqualInstallment")
    void test_isEqualInstallment() throws Exception {
        for (AmortizationMethod v : AmortizationMethod.values()) {
            assertNotNull(v.isEqualInstallment());
        }
    }

    @Test
    @DisplayName("Test isEqualPrincipal")
    void test_isEqualPrincipal() throws Exception {
        for (AmortizationMethod v : AmortizationMethod.values()) {
            assertNotNull(v.isEqualPrincipal());
        }
    }
}