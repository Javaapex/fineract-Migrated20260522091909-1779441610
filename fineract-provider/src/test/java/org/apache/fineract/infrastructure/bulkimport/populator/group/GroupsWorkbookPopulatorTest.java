package org.apache.fineract.infrastructure.bulkimport.populator.group;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupsWorkbookPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GroupsWorkbookPopulator obj = new GroupsWorkbookPopulator(null, null, null, null);
        assertNotNull(obj);
    }
}