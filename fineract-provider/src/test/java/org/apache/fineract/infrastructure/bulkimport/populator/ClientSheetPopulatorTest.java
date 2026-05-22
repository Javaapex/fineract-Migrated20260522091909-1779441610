package org.apache.fineract.infrastructure.bulkimport.populator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientSheetPopulatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ClientSheetPopulator.class);
        assertNotNull(ClientSheetPopulator.OFFICE_NAME_COL);
        assertNotNull(ClientSheetPopulator.CLIENT_NAME_COL);
        assertNotNull(ClientSheetPopulator.CLIENT_ID_COL);
    }
}