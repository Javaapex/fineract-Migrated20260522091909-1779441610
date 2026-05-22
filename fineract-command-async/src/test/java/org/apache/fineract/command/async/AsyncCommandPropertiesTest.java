package org.apache.fineract.command.async;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AsyncCommandPropertiesTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AsyncCommandProperties obj = new AsyncCommandProperties();
        assertNotNull(obj);
    }
}