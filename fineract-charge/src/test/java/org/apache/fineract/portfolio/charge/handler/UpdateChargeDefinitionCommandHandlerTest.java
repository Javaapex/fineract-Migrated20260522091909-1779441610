package org.apache.fineract.portfolio.charge.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateChargeDefinitionCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateChargeDefinitionCommandHandler obj = new UpdateChargeDefinitionCommandHandler();
        assertNotNull(obj);
    }
}