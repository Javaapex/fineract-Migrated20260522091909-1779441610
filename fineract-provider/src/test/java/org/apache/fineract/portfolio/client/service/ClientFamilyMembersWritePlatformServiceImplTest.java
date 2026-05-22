package org.apache.fineract.portfolio.client.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientFamilyMembersWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientFamilyMembersWritePlatformServiceImpl obj = new ClientFamilyMembersWritePlatformServiceImpl(null, null, null, null, null);
        assertNotNull(obj);
    }
}