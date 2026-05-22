package org.apache.fineract.portfolio.client.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientTemplateReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientTemplateReadPlatformServiceImpl obj = new ClientTemplateReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}