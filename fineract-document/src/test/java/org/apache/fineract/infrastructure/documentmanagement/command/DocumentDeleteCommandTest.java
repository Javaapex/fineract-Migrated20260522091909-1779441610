package org.apache.fineract.infrastructure.documentmanagement.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DocumentDeleteCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DocumentDeleteCommand obj = new DocumentDeleteCommand();
        assertNotNull(obj);
    }
}