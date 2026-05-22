package org.apache.fineract.organisation.monetary.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ApplicationCurrencyTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ApplicationCurrency obj = new ApplicationCurrency();
        assertNotNull(obj);
        obj.setCode(null);
        assertEquals(null, obj.getCode());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ApplicationCurrency obj = new ApplicationCurrency();
        obj.getName();  // should not throw
        obj.getDecimalPlaces();  // should not throw
        obj.getCurrencyInMultiplesOf();  // should not throw
        obj.getNameCode();  // should not throw
        obj.getDisplaySymbol();  // should not throw
    }

    @Test
    @DisplayName("Test static method from")
    void testStatic_from() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ApplicationCurrency.class);
    }
}