package org.apache.fineract.portfolio.address.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AddressReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AddressReadPlatformServiceImpl obj = new AddressReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}