package org.apache.fineract.infrastructure.event.external.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalEventConfigurationUpdateRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalEventConfigurationUpdateRequest obj = new ExternalEventConfigurationUpdateRequest();
        assertNotNull(obj);
    }
}