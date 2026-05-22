package org.apache.fineract.infrastructure.documentmanagement.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DocumentDeleteCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DocumentDeleteCommandHandler obj = new DocumentDeleteCommandHandler();
        assertNotNull(obj);
    }
}