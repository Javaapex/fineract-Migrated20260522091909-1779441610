package org.apache.fineract.infrastructure.businessdate.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessDateWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BusinessDateWritePlatformServiceImpl obj = new BusinessDateWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}