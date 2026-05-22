package org.apache.fineract.infrastructure.event.external.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EnableExternalEventQueueConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        EnableExternalEventQueueCondition obj = new EnableExternalEventQueueCondition();
        assertNotNull(obj);
    }
}