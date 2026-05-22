package org.apache.fineract.infrastructure.bulkimport.populator.users;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UserWorkbookPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UserWorkbookPopulator obj = new UserWorkbookPopulator(null, null, null);
        assertNotNull(obj);
    }
}