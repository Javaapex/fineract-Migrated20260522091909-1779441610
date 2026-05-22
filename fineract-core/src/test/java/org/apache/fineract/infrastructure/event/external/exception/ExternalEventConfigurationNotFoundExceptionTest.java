package org.apache.fineract.infrastructure.event.external.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalEventConfigurationNotFoundExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalEventConfigurationNotFoundException obj = new ExternalEventConfigurationNotFoundException();
        assertNotNull(obj);
    }
}