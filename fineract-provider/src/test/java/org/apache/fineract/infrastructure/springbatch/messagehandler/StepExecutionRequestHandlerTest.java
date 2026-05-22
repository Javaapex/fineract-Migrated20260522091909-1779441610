package org.apache.fineract.infrastructure.springbatch.messagehandler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StepExecutionRequestHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StepExecutionRequestHandler obj = new StepExecutionRequestHandler();
        assertNotNull(obj);
    }
}