package org.apache.fineract.organisation.monetary.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CurrenciesApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CurrenciesApiResource obj = new CurrenciesApiResource();
        assertNotNull(obj);
    }
}