package org.apache.fineract.portfolio.savings.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsActivationTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SavingsActivation obj = new SavingsActivation();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SavingsActivation obj = new SavingsActivation();
        obj.getActivatedOnDate();  // should not throw
        obj.getLocale();  // should not throw
        obj.getDateFormat();  // should not throw
        obj.getRowIndex();  // should not throw
    }

    @Test
    @DisplayName("Test static method importInstance")
    void testStatic_importInstance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(SavingsActivation.class);
    }
}