package org.apache.fineract.organisation.office.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateOfficeTransactionCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateOfficeTransactionCommandHandler obj = new CreateOfficeTransactionCommandHandler(null);
        assertNotNull(obj);
    }
}