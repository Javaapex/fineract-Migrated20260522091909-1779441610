package org.apache.fineract.accounting.closure.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateGLClosureCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateGLClosureCommandHandler obj = new UpdateGLClosureCommandHandler();
        assertNotNull(obj);
    }
}