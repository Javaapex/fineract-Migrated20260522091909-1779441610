package org.apache.fineract.infrastructure.core.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ContextHolderTest {

    @Test
    @DisplayName("Test interface exists")
    void testInterfaceExists() throws Exception {
        assertNotNull(ContextHolder.class);
    }
}