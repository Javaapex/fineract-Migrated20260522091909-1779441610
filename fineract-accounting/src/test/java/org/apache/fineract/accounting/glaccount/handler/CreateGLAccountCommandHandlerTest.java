package org.apache.fineract.accounting.glaccount.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateGLAccountCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreateGLAccountCommandHandler obj = new CreateGLAccountCommandHandler();
        assertNotNull(obj);
    }
}