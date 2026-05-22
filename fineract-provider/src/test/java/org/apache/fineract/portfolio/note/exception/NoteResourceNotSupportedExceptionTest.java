package org.apache.fineract.portfolio.note.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NoteResourceNotSupportedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        NoteResourceNotSupportedException obj = new NoteResourceNotSupportedException(null);
        assertNotNull(obj);
    }
}