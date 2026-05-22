package org.apache.fineract.portfolio.tax.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxComponentNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TaxComponentNotFoundException obj = new TaxComponentNotFoundException(null);
        assertNotNull(obj);
    }
}