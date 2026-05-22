package org.apache.fineract.cob.listener;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class COBExecutionListenerRunnerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        COBExecutionListenerRunner obj = new COBExecutionListenerRunner(null, "test");
        assertNotNull(obj);
    }
}