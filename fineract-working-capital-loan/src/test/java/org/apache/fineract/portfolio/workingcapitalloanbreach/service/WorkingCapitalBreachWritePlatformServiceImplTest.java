package org.apache.fineract.portfolio.workingcapitalloanbreach.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalBreachWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalBreachWritePlatformServiceImpl obj = new WorkingCapitalBreachWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}