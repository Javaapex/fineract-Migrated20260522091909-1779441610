package org.apache.fineract.infrastructure.bulkimport.populator.centers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CentersWorkbookPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CentersWorkbookPopulator obj = new CentersWorkbookPopulator(null, null, null);
        assertNotNull(obj);
    }
}