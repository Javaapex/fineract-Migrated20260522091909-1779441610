package org.apache.fineract.infrastructure.core.persistence;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FlushModeHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FlushModeHandler obj = new FlushModeHandler();
        assertNotNull(obj);
    }
}