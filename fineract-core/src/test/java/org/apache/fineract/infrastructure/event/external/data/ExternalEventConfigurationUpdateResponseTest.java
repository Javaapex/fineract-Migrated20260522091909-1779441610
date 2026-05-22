package org.apache.fineract.infrastructure.event.external.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalEventConfigurationUpdateResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalEventConfigurationUpdateResponse obj = new ExternalEventConfigurationUpdateResponse();
        assertNotNull(obj);
    }
}