package org.apache.fineract.portfolio.savings.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GSIMContainerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GSIMContainer obj = new GSIMContainer(null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getGsimId();
        obj.getGroupId();
        obj.getAccountNumber();
        obj.getChildGSIMAccounts();
        obj.getparentBalance();
        obj.getSavingsStatus();
    }
}