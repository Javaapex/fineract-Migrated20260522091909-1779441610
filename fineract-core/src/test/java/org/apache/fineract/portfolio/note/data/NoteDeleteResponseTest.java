package org.apache.fineract.portfolio.note.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NoteDeleteResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NoteDeleteResponse obj = new NoteDeleteResponse();
        assertNotNull(obj);
    }
}