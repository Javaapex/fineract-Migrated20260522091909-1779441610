package org.apache.fineract.portfolio.accountdetails.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsSummaryCustomTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsSummaryCustom obj = new SavingsSummaryCustom(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getAccountNo();
        obj.getId();
    }
}