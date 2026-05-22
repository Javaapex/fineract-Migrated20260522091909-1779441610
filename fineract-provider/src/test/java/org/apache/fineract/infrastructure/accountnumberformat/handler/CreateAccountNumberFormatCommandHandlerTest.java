package org.apache.fineract.infrastructure.accountnumberformat.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateAccountNumberFormatCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateAccountNumberFormatCommandHandler obj = new CreateAccountNumberFormatCommandHandler(null);
        assertNotNull(obj);
    }
}