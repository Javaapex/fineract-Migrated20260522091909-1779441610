package org.apache.fineract.portfolio.note.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NoteDeleteCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NoteDeleteCommandHandler obj = new NoteDeleteCommandHandler();
        assertNotNull(obj);
    }
}