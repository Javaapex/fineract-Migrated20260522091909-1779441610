package org.apache.fineract.portfolio.note.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NotesApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NotesApiResource obj = new NotesApiResource();
        assertNotNull(obj);
    }
}