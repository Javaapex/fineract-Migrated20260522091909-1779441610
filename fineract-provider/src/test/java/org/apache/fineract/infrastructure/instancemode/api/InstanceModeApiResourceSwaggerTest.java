package org.apache.fineract.infrastructure.instancemode.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InstanceModeApiResourceSwaggerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InstanceModeApiResourceSwagger obj = new InstanceModeApiResourceSwagger();
        assertNotNull(obj);
    }
}