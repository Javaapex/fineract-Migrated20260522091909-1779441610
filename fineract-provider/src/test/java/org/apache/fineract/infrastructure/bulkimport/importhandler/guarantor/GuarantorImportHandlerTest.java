package org.apache.fineract.infrastructure.bulkimport.importhandler.guarantor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GuarantorImportHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GuarantorImportHandler obj = new GuarantorImportHandler(null);
        assertNotNull(obj);
    }
}