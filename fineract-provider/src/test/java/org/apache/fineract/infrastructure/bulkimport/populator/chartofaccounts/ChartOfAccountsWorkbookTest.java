package org.apache.fineract.infrastructure.bulkimport.populator.chartofaccounts;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChartOfAccountsWorkbookTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ChartOfAccountsWorkbook obj = new ChartOfAccountsWorkbook(new java.util.ArrayList<>(), new java.util.ArrayList<>(), new java.util.ArrayList<>());
        assertNotNull(obj);
    }
}