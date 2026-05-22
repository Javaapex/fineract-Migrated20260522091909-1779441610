package org.apache.fineract.portfolio.note.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NoteNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        NoteNotFoundException obj = new NoteNotFoundException(null);
        assertNotNull(obj);
    }
}