package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupSavingsIndividualMonitoringWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        GroupSavingsIndividualMonitoringWritePlatformServiceImpl obj = new GroupSavingsIndividualMonitoringWritePlatformServiceImpl();
        assertNotNull(obj);
        obj.setIsAcceptingChild(null);
    }
}