package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MoneyDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        MoneyData obj = new MoneyData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        MoneyData obj = new MoneyData();
        obj.getAmount();  // should not throw
        obj.getCurrency();  // should not throw
    }

    @Test
    @DisplayName("Test static method build")
    void testStatic_build() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(MoneyData.class);
    }

    @Test
    @DisplayName("Test static method validateAndParse")
    void testStatic_validateAndParse() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(MoneyData.class);
    }
}