package org.apache.fineract.infrastructure.entityaccess.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateEntityToEntityMappingCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateEntityToEntityMappingCommandHandler obj = new UpdateEntityToEntityMappingCommandHandler(null);
        assertNotNull(obj);
    }
}