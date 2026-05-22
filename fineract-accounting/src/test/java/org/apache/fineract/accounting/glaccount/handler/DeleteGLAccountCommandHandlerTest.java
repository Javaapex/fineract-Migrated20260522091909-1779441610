package org.apache.fineract.accounting.glaccount.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteGLAccountCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DeleteGLAccountCommandHandler obj = new DeleteGLAccountCommandHandler();
        assertNotNull(obj);
    }
}