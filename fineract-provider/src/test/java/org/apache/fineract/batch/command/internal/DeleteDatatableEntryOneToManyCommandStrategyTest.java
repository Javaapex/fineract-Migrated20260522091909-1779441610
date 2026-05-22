package org.apache.fineract.batch.command.internal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteDatatableEntryOneToManyCommandStrategyTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DeleteDatatableEntryOneToManyCommandStrategy obj = new DeleteDatatableEntryOneToManyCommandStrategy();
        assertNotNull(obj);
    }
}