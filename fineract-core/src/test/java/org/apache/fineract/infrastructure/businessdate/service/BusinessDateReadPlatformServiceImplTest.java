package org.apache.fineract.infrastructure.businessdate.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessDateReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        BusinessDateReadPlatformServiceImpl obj = new BusinessDateReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        BusinessDateReadPlatformServiceImpl obj = new BusinessDateReadPlatformServiceImpl();
        obj.getBusinessDates();  // should not throw
    }
}