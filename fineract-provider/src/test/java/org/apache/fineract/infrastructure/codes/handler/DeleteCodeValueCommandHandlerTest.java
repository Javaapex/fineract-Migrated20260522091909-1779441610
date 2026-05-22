package org.apache.fineract.infrastructure.codes.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteCodeValueCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteCodeValueCommandHandler obj = new DeleteCodeValueCommandHandler(null);
        assertNotNull(obj);
    }
}