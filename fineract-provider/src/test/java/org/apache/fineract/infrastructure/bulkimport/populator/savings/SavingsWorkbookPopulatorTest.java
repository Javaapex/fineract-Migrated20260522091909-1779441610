package org.apache.fineract.infrastructure.bulkimport.populator.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsWorkbookPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsWorkbookPopulator obj = new SavingsWorkbookPopulator(null, null, null, null, null);
        assertNotNull(obj);
    }
}