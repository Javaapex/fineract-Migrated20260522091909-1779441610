package org.apache.fineract.infrastructure.dataqueries.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteOneToManyDatatableEntryCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DeleteOneToManyDatatableEntryCommandHandler obj = new DeleteOneToManyDatatableEntryCommandHandler();
        assertNotNull(obj);
    }
}