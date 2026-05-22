package org.apache.fineract.organisation.office.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OfficeDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        OfficeData obj = new OfficeData(null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.hasIdentifyOf();
    }
}