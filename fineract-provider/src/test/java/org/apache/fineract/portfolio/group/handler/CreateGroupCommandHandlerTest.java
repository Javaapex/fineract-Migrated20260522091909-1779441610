package org.apache.fineract.portfolio.group.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateGroupCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateGroupCommandHandler obj = new CreateGroupCommandHandler(null);
        assertNotNull(obj);
    }
}