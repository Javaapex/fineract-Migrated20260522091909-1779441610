package org.apache.fineract.infrastructure.bulkimport.populator.office;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OfficeWorkbookPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        OfficeWorkbookPopulator obj = new OfficeWorkbookPopulator(new java.util.ArrayList<>());
        assertNotNull(obj);
    }
}