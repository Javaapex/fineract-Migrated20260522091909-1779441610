package org.apache.fineract.infrastructure.codes.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateCodeValueCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateCodeValueCommandHandler obj = new CreateCodeValueCommandHandler(null);
        assertNotNull(obj);
    }
}