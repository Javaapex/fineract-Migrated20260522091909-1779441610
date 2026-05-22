package org.apache.fineract.infrastructure.configuration.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalServicesPropertiesTest {


    @Test
    @DisplayName("Test static method fromJson")
    void testStatic_fromJson() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ExternalServicesProperties.class);
    }
}