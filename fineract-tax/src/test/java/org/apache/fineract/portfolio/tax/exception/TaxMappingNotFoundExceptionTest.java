package org.apache.fineract.portfolio.tax.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxMappingNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TaxMappingNotFoundException obj = new TaxMappingNotFoundException(null);
        assertNotNull(obj);
    }
}