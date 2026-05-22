package org.apache.fineract.infrastructure.event.external.service.validation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SimpleExternalEventSourceProviderTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SimpleExternalEventSourceProvider obj = new SimpleExternalEventSourceProvider(null);
        assertNotNull(obj);
    }
}