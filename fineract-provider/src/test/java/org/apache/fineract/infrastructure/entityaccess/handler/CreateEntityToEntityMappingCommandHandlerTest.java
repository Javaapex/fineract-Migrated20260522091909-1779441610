package org.apache.fineract.infrastructure.entityaccess.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateEntityToEntityMappingCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateEntityToEntityMappingCommandHandler obj = new CreateEntityToEntityMappingCommandHandler(null);
        assertNotNull(obj);
    }
}