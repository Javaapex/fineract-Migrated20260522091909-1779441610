package org.apache.fineract.infrastructure.dataqueries.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateOneToOneDatatableEntryCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateOneToOneDatatableEntryCommandHandler obj = new UpdateOneToOneDatatableEntryCommandHandler();
        assertNotNull(obj);
    }
}