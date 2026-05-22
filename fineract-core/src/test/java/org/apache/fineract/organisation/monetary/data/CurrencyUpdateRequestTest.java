package org.apache.fineract.organisation.monetary.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CurrencyUpdateRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CurrencyUpdateRequest obj = new CurrencyUpdateRequest();
        assertNotNull(obj);
    }
}