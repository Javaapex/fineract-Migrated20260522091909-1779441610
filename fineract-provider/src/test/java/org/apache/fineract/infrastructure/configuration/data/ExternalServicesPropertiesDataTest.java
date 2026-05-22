package org.apache.fineract.infrastructure.configuration.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalServicesPropertiesDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalServicesPropertiesData obj = new ExternalServicesPropertiesData();
        assertNotNull(obj);
    }
}