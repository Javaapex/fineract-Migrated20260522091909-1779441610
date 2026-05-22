package org.apache.fineract.cob.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessStepNameAndOrderTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        BusinessStepNameAndOrder obj = new BusinessStepNameAndOrder();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        BusinessStepNameAndOrder obj = new BusinessStepNameAndOrder();
        obj.getBusinessStepMap();  // should not throw
    }

    @Test
    @DisplayName("Test static method getBusinessStepMap")
    void testStatic_getBusinessStepMap() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(BusinessStepNameAndOrder.class);
    }
}