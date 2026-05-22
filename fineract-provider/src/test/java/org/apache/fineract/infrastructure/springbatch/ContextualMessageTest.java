package org.apache.fineract.infrastructure.springbatch;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ContextualMessageTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ContextualMessage obj = new ContextualMessage();
        assertNotNull(obj);
    }
}