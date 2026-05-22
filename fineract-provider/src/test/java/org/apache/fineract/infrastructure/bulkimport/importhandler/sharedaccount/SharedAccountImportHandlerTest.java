package org.apache.fineract.infrastructure.bulkimport.importhandler.sharedaccount;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SharedAccountImportHandlerTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(SharedAccountImportHandler.class);
        assertNotNull(SharedAccountImportHandler.ZERO);
        assertNotNull(SharedAccountImportHandler.SHARE);
        assertNotNull(SharedAccountImportHandler.EMPTY_STR);
        assertNotNull(SharedAccountImportHandler.LOG);
    }
}