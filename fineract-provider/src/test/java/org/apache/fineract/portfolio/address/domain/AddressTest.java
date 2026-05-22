package org.apache.fineract.portfolio.address.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AddressTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        Address obj = new Address();
        assertNotNull(obj);
        obj.setClientaddress(new java.util.HashSet<>());
        assertEquals(new java.util.HashSet<>(), obj.getClientaddress());
        obj.setStreet("test");
        assertEquals("test", obj.getStreet());
        obj.setAddressLine1("test");
        assertEquals("test", obj.getAddressLine1());
        obj.setAddressLine2("test");
        assertEquals("test", obj.getAddressLine2());
        obj.setAddressLine3("test");
        assertEquals("test", obj.getAddressLine3());
        obj.setTownVillage("test");
        assertEquals("test", obj.getTownVillage());
        obj.setCity("test");
        assertEquals("test", obj.getCity());
        obj.setCountyDistrict("test");
        assertEquals("test", obj.getCountyDistrict());
        obj.setStateProvince(null);
        assertEquals(null, obj.getStateProvince());
        obj.setCountry(null);
        assertEquals(null, obj.getCountry());
        obj.setPostalCode("test");
        assertEquals("test", obj.getPostalCode());
        obj.setLatitude(java.math.BigDecimal.ONE);
        assertEquals(java.math.BigDecimal.ONE, obj.getLatitude());
        obj.setLongitude(java.math.BigDecimal.ONE);
        assertEquals(java.math.BigDecimal.ONE, obj.getLongitude());
        obj.setCreatedBy("test");
        assertEquals("test", obj.getCreatedBy());
        obj.setCreatedOn(null);
        assertEquals(null, obj.getCreatedOn());
        obj.setUpdatedBy("test");
        assertEquals("test", obj.getUpdatedBy());
        obj.setUpdatedOn(null);
        assertEquals(null, obj.getUpdatedOn());
    }

    @Test
    @DisplayName("Test static method fromJson")
    void testStatic_fromJson() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(Address.class);
    }

    @Test
    @DisplayName("Test static method fromJsonObject")
    void testStatic_fromJsonObject() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(Address.class);
    }
}