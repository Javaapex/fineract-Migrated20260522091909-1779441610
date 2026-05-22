package org.apache.fineract.infrastructure.bulkimport.importhandler.center;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CenterImportHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CenterImportHandler obj = new CenterImportHandler(null, null);
        assertNotNull(obj);
    }
}