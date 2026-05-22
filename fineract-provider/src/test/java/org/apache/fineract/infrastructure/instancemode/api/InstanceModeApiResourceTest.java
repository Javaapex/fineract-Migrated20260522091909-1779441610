package org.apache.fineract.infrastructure.instancemode.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InstanceModeApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InstanceModeApiResource obj = new InstanceModeApiResource();
        assertNotNull(obj);
    }
}