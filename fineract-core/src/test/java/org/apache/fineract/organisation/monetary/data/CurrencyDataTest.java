package org.apache.fineract.organisation.monetary.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CurrencyDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CurrencyData obj = new CurrencyData("test");
        assertNotNull(obj);
    }
}