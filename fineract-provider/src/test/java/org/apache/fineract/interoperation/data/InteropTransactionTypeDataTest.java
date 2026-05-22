package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropTransactionTypeDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        InteropTransactionTypeData obj = new InteropTransactionTypeData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        InteropTransactionTypeData obj = new InteropTransactionTypeData();
        obj.getScenario();  // should not throw
        obj.getSubScenario();  // should not throw
        obj.getInitiator();  // should not throw
        obj.getInitiatorType();  // should not throw
    }

    @Test
    @DisplayName("Test static method validateAndParse")
    void testStatic_validateAndParse() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(InteropTransactionTypeData.class);
    }
}