package org.apache.fineract.portfolio.charge.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateChargeDefinitionCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreateChargeDefinitionCommandHandler obj = new CreateChargeDefinitionCommandHandler();
        assertNotNull(obj);
    }
}