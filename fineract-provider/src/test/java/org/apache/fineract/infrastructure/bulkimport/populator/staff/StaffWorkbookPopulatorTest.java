package org.apache.fineract.infrastructure.bulkimport.populator.staff;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffWorkbookPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        StaffWorkbookPopulator obj = new StaffWorkbookPopulator(null);
        assertNotNull(obj);
    }
}