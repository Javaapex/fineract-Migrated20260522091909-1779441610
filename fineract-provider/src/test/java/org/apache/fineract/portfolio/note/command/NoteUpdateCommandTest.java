package org.apache.fineract.portfolio.note.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NoteUpdateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NoteUpdateCommand obj = new NoteUpdateCommand();
        assertNotNull(obj);
    }
}