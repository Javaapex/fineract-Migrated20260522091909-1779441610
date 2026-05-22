package org.apache.fineract.portfolio.savings.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecurringDepositProductsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RecurringDepositProductsApiResource obj = new RecurringDepositProductsApiResource();
        assertNotNull(obj);
    }
}