package org.apache.fineract.organisation.holiday.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HolidaysApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HolidaysApiResource obj = new HolidaysApiResource();
        assertNotNull(obj);
    }
}