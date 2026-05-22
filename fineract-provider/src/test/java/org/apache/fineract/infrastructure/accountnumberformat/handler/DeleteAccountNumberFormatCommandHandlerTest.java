package org.apache.fineract.infrastructure.accountnumberformat.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteAccountNumberFormatCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteAccountNumberFormatCommandHandler obj = new DeleteAccountNumberFormatCommandHandler(null);
        assertNotNull(obj);
    }
}