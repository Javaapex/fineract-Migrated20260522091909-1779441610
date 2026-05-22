package org.apache.fineract.infrastructure.bulkimport.populator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PersonnelSheetPopulatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(PersonnelSheetPopulator.class);
        assertNotNull(PersonnelSheetPopulator.OFFICE_NAME_COL);
        assertNotNull(PersonnelSheetPopulator.STAFF_NAME_COL);
        assertNotNull(PersonnelSheetPopulator.STAFF_ID_COL);
    }
}