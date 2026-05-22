package org.apache.fineract.infrastructure.dataqueries.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateOneToManyDatatableEntryCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateOneToManyDatatableEntryCommandHandler obj = new UpdateOneToManyDatatableEntryCommandHandler();
        assertNotNull(obj);
    }
}