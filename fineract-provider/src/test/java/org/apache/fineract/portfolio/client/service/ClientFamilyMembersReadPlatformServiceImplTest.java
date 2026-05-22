package org.apache.fineract.portfolio.client.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientFamilyMembersReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ClientFamilyMembersReadPlatformServiceImpl obj = new ClientFamilyMembersReadPlatformServiceImpl(null, null, null);
        assertNotNull(obj);
        obj.getClientFamilyMembers();
        obj.getClientFamilyMember();
    }
}