package org.apache.fineract.portfolio.tax.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxGroupNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TaxGroupNotFoundException obj = new TaxGroupNotFoundException(null);
        assertNotNull(obj);
    }
}