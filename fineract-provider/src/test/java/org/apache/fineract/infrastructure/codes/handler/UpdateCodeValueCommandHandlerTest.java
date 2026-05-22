package org.apache.fineract.infrastructure.codes.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateCodeValueCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateCodeValueCommandHandler obj = new UpdateCodeValueCommandHandler(null);
        assertNotNull(obj);
    }
}