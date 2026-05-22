package org.apache.fineract.organisation.teller.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateCashierAllocationCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateCashierAllocationCommandHandler obj = new UpdateCashierAllocationCommandHandler();
        assertNotNull(obj);
    }
}