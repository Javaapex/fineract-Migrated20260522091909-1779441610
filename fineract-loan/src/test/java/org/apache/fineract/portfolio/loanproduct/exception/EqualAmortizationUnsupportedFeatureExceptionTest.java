package org.apache.fineract.portfolio.loanproduct.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EqualAmortizationUnsupportedFeatureExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EqualAmortizationUnsupportedFeatureException obj = new EqualAmortizationUnsupportedFeatureException("test", "test");
        assertNotNull(obj);
    }
}