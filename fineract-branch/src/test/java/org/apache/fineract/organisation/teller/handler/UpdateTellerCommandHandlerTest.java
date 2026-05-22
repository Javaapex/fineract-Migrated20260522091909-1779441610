package org.apache.fineract.organisation.teller.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateTellerCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateTellerCommandHandler obj = new UpdateTellerCommandHandler();
        assertNotNull(obj);
    }
}