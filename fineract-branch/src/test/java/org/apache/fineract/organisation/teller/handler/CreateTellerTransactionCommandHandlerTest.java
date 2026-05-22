package org.apache.fineract.organisation.teller.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateTellerTransactionCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreateTellerTransactionCommandHandler obj = new CreateTellerTransactionCommandHandler();
        assertNotNull(obj);
    }
}