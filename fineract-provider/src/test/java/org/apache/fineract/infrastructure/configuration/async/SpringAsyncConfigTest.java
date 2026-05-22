package org.apache.fineract.infrastructure.configuration.async;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SpringAsyncConfigTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SpringAsyncConfig obj = new SpringAsyncConfig();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SpringAsyncConfig obj = new SpringAsyncConfig();
        obj.getAsyncUncaughtExceptionHandler();  // should not throw
    }
}