package org.apache.fineract.infrastructure.bulkimport.populator.shareaccount;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SharedAccountWorkBookPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SharedAccountWorkBookPopulator obj = new SharedAccountWorkBookPopulator(null, null, null);
        assertNotNull(obj);
    }
}