package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropKycResponseDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InteropKycResponseData obj = new InteropKycResponseData(1L, 1L, 1L, new java.util.HashMap<>(), null, "test", "test", "test", "test", null, null, null, "test", "test");
        assertNotNull(obj);
        obj.getNationality();
        obj.getDateOfBirth();
        obj.getContactPhone();
        obj.getGender();
        obj.getIdDocument();
        obj.getPostalAddress();
        obj.getSubjectName();
        obj.getEmailAddress();
        obj.getBirthCountry();
    }
}