package org.apache.fineract.infrastructure.dataqueries.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateDatatableCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreateDatatableCommandHandler obj = new CreateDatatableCommandHandler();
        assertNotNull(obj);
    }
}