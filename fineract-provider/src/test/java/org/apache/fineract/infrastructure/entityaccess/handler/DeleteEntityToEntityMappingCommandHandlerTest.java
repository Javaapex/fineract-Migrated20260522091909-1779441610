package org.apache.fineract.infrastructure.entityaccess.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteEntityToEntityMappingCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteEntityToEntityMappingCommandHandler obj = new DeleteEntityToEntityMappingCommandHandler(null);
        assertNotNull(obj);
    }
}