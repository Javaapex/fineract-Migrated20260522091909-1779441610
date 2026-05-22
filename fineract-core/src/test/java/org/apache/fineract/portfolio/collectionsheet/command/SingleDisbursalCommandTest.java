package org.apache.fineract.portfolio.collectionsheet.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SingleDisbursalCommandTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SingleDisbursalCommand obj = new SingleDisbursalCommand(null, null, null);
        assertNotNull(obj);
        obj.getLoanId();
        obj.getTransactionAmount();
        obj.getTransactionDate();
    }
}