package org.apache.fineract.infrastructure.event.external.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaskExecutorConstantTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TaskExecutorConstant obj = new TaskExecutorConstant();
        assertNotNull(obj);
    }
}