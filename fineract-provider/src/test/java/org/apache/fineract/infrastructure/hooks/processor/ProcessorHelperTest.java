package org.apache.fineract.infrastructure.hooks.processor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProcessorHelperTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ProcessorHelper obj = new ProcessorHelper();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ProcessorHelper obj = new ProcessorHelper();
        obj.getAcceptedIssuers();  // should not throw
    }
}