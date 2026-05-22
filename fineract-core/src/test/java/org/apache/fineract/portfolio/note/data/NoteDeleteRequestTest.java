package org.apache.fineract.portfolio.note.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NoteDeleteRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NoteDeleteRequest obj = new NoteDeleteRequest();
        assertNotNull(obj);
    }
}