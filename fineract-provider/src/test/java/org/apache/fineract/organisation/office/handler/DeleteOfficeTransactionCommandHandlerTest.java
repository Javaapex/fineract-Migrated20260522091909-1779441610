package org.apache.fineract.organisation.office.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteOfficeTransactionCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteOfficeTransactionCommandHandler obj = new DeleteOfficeTransactionCommandHandler(null);
        assertNotNull(obj);
    }
}