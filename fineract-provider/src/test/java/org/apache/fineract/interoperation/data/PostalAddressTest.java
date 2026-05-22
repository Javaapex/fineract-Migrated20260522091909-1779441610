package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PostalAddressTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PostalAddress obj = new PostalAddress("test", "test", "test", "test", "test", "test");
        assertNotNull(obj);
        obj.getAddressLine1();
        obj.getAddressLine2();
        obj.getCity();
        obj.getStateProvince();
        obj.getPostalCode();
        obj.getCountry();
    }
}