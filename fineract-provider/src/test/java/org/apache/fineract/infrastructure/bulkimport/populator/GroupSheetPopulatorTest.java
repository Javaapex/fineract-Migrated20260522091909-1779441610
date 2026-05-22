package org.apache.fineract.infrastructure.bulkimport.populator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupSheetPopulatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(GroupSheetPopulator.class);
        assertNotNull(GroupSheetPopulator.OFFICE_NAME_COL);
        assertNotNull(GroupSheetPopulator.GROUP_NAME_COL);
        assertNotNull(GroupSheetPopulator.GROUP_ID_COL);
    }
}