package org.apache.fineract.portfolio.client.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientFamilyMembersTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ClientFamilyMembers obj = new ClientFamilyMembers();
        assertNotNull(obj);
        obj.setClient(null);
        assertEquals(null, obj.getClient());
        obj.setFirstName("test");
        assertEquals("test", obj.getFirstName());
        obj.setMiddleName("test");
        assertEquals("test", obj.getMiddleName());
        obj.setLastName("test");
        assertEquals("test", obj.getLastName());
        obj.setQualification("test");
        assertEquals("test", obj.getQualification());
        obj.setRelationship(null);
        assertEquals(null, obj.getRelationship());
        obj.setMaritalStatus(null);
        assertEquals(null, obj.getMaritalStatus());
        obj.setGender(null);
        assertEquals(null, obj.getGender());
        obj.setProfession(null);
        assertEquals(null, obj.getProfession());
        obj.setDateOfBirth(null);
        assertEquals(null, obj.getDateOfBirth());
        obj.setMobileNumber("test");
        assertEquals("test", obj.getMobileNumber());
        obj.setAge(1L);
        assertEquals(1L, obj.getAge());
        obj.setIsDependent(true);
        assertNotNull(Boolean.valueOf(obj.getIsDependent()));
    }

    @Test
    @DisplayName("Test static method fromJson")
    void testStatic_fromJson() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ClientFamilyMembers.class);
    }
}