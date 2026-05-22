package org.apache.fineract.infrastructure.documentmanagement.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DocumentCreateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DocumentCreateCommandHandler obj = new DocumentCreateCommandHandler();
        assertNotNull(obj);
    }
}