package org.apache.fineract.infrastructure.event.external.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalEventResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExternalEventResponse obj = new ExternalEventResponse();
        assertNotNull(obj);
    }
}