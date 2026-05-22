package org.apache.fineract.infrastructure.core.filters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BatchCallHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BatchCallHandler obj = new BatchCallHandler();
        assertNotNull(obj);
    }
}