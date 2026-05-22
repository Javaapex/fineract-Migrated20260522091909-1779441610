package org.apache.fineract.portfolio.note.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NoteCreateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NoteCreateCommandHandler obj = new NoteCreateCommandHandler();
        assertNotNull(obj);
    }
}