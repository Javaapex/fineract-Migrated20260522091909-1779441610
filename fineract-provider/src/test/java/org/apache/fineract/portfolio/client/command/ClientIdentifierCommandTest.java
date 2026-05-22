package org.apache.fineract.portfolio.client.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientIdentifierCommandTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientIdentifierCommand obj = new ClientIdentifierCommand(null, null, null, null);
        assertNotNull(obj);
        obj.getDocumentTypeId();
        obj.getDocumentKey();
        obj.getDescription();
    }
}