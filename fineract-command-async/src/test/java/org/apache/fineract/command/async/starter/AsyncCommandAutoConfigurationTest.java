package org.apache.fineract.command.async.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AsyncCommandAutoConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AsyncCommandAutoConfiguration obj = new AsyncCommandAutoConfiguration();
        assertNotNull(obj);
    }
}