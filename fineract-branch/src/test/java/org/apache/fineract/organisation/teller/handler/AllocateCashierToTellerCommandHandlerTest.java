package org.apache.fineract.organisation.teller.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AllocateCashierToTellerCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AllocateCashierToTellerCommandHandler obj = new AllocateCashierToTellerCommandHandler();
        assertNotNull(obj);
    }
}