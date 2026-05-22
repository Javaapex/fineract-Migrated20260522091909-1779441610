package org.apache.fineract.portfolio.tax.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxGroupRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TaxGroupRequest obj = new TaxGroupRequest();
        assertNotNull(obj);
    }
}