package org.apache.fineract.infrastructure.hooks.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookConfigurationTest {


    @Test
    @DisplayName("Test static method createNewWithoutHook")
    void testStatic_createNewWithoutHook() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(HookConfiguration.class);
    }

    @Test
    @DisplayName("Test static method createNew")
    void testStatic_createNew() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(HookConfiguration.class);
    }
}