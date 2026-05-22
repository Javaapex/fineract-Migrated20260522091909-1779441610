package org.apache.fineract.infrastructure.bulkimport.importhandler.chartofaccounts;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChartOfAccountsImportHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ChartOfAccountsImportHandler obj = new ChartOfAccountsImportHandler(null, null);
        assertNotNull(obj);
    }
}