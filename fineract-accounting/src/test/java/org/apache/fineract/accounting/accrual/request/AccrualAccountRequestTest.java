package org.apache.fineract.accounting.accrual.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccrualAccountRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccrualAccountRequest obj = new AccrualAccountRequest();
        assertNotNull(obj);
    }
}