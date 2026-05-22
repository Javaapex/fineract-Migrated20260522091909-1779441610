package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropKycDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropKycData obj = new InteropKycData("test", "test", "test", "test", "test", "test", "test", "test", "test", "test", "test", "test", "test", "test", "test", "test", "test", "test");
        assertNotNull(obj);
        obj.getNationality();
        obj.getDateOfBirth();
        obj.getContactPhone();
        obj.getGender();
        obj.getEmail();
        obj.getIdType();
        obj.getIdNo();
        obj.getDescription();
        obj.getCountry();
        obj.getAddressLine1();
    }
}