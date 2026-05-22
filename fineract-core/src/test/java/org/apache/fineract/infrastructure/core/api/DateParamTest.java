package org.apache.fineract.infrastructure.core.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DateParamTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DateParam obj = new DateParam(null);
        assertNotNull(obj);
        obj.getDate();
    }
}