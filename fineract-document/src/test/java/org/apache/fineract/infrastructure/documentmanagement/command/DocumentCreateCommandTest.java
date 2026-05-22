package org.apache.fineract.infrastructure.documentmanagement.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DocumentCreateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DocumentCreateCommand obj = new DocumentCreateCommand();
        assertNotNull(obj);
    }
}