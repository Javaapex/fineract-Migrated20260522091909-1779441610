package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GeoCodeDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GeoCodeData obj = new GeoCodeData("test", "test");
        assertNotNull(obj);
        obj.getLatitude();
        obj.getLongitude();
    }
}