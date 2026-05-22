package org.apache.fineract.accounting.accrual.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccrualAccountingApiResourceSwaggerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccrualAccountingApiResourceSwagger obj = new AccrualAccountingApiResourceSwagger();
        assertNotNull(obj);
    }
}