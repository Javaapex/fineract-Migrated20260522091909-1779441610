package org.apache.fineract.infrastructure.bulkimport.populator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CenterSheetPopulatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(CenterSheetPopulator.class);
        assertNotNull(CenterSheetPopulator.OFFICE_NAME_COL);
        assertNotNull(CenterSheetPopulator.CENTER_NAME_COL);
        assertNotNull(CenterSheetPopulator.CENTER_ID_COL);
    }
}