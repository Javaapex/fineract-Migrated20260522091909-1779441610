package org.apache.fineract.organisation.teller.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CashierAlreadyAllocatedTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CashierAlreadyAllocated obj = new CashierAlreadyAllocated();
        assertNotNull(obj);
    }
}