package org.apache.fineract.portfolio.client.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateClientAddressCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateClientAddressCommandHandler obj = new UpdateClientAddressCommandHandler(null);
        assertNotNull(obj);
    }
}