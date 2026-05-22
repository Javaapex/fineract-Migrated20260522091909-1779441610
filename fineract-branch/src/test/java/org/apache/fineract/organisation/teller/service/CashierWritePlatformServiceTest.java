package org.apache.fineract.organisation.teller.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CashierWritePlatformServiceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CashierWritePlatformService obj = new CashierWritePlatformService();
        assertNotNull(obj);
    }
}