package org.apache.fineract.portfolio.account.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateAccountTransferCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreateAccountTransferCommandHandler obj = new CreateAccountTransferCommandHandler();
        assertNotNull(obj);
    }
}