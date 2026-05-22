package org.apache.fineract.portfolio.savings.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsProductsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsProductsApiResource obj = new SavingsProductsApiResource();
        assertNotNull(obj);
    }
}