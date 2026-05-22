package org.apache.fineract.portfolio.tax.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TaxValidator obj = new TaxValidator(null);
        assertNotNull(obj);
    }
}