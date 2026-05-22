package org.apache.fineract.portfolio.group.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DisassociateClientsFromGroupCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DisassociateClientsFromGroupCommandHandler obj = new DisassociateClientsFromGroupCommandHandler(null);
        assertNotNull(obj);
    }
}