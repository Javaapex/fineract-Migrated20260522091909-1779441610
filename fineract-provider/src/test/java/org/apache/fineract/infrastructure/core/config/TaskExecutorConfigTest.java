package org.apache.fineract.infrastructure.core.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaskExecutorConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TaskExecutorConfig obj = new TaskExecutorConfig();
        assertNotNull(obj);
    }
}