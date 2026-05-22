package org.apache.fineract.portfolio.client.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientAddressReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientAddressReadPlatformServiceImpl obj = new ClientAddressReadPlatformServiceImpl(null, null);
        assertNotNull(obj);
    }
}