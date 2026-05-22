package org.apache.fineract.portfolio.note.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NoteCreateRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NoteCreateRequest obj = new NoteCreateRequest();
        assertNotNull(obj);
    }
}