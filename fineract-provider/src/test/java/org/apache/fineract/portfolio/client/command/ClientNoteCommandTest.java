package org.apache.fineract.portfolio.client.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientNoteCommandTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientNoteCommand obj = new ClientNoteCommand(null);
        assertNotNull(obj);
    }
}