package org.apache.fineract.useradministration.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChangeUserPasswordCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ChangeUserPasswordCommandHandler obj = new ChangeUserPasswordCommandHandler(null);
        assertNotNull(obj);
    }
}