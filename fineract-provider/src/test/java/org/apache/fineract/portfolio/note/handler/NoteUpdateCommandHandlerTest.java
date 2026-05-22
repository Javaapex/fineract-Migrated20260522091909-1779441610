package org.apache.fineract.portfolio.note.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NoteUpdateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NoteUpdateCommandHandler obj = new NoteUpdateCommandHandler();
        assertNotNull(obj);
    }
}