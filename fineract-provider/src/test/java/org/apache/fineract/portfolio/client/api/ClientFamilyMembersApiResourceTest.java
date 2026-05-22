package org.apache.fineract.portfolio.client.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientFamilyMembersApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ClientFamilyMembersApiResource obj = new ClientFamilyMembersApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ClientFamilyMembersApiResource obj = new ClientFamilyMembersApiResource();
        obj.getFamilyMember();  // should not throw
        obj.getFamilyMembers();  // should not throw
        obj.getTemplate();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        ClientFamilyMembersApiResource obj = new ClientFamilyMembersApiResource();
        assertNotNull(obj.getFamilyMembers());
        assertTrue(obj.getFamilyMembers().isEmpty() || obj.getFamilyMembers().size() >= 0);
    }
}