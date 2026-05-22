package org.apache.fineract.accounting.glaccount.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateGLAccountCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateGLAccountCommandHandler obj = new UpdateGLAccountCommandHandler();
        assertNotNull(obj);
    }
}