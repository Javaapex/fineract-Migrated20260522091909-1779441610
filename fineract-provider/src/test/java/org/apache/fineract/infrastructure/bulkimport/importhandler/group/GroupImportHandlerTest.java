package org.apache.fineract.infrastructure.bulkimport.importhandler.group;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupImportHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GroupImportHandler obj = new GroupImportHandler(null, null);
        assertNotNull(obj);
    }
}