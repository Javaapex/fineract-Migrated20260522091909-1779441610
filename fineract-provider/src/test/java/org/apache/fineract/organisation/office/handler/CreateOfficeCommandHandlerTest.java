package org.apache.fineract.organisation.office.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateOfficeCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateOfficeCommandHandler obj = new CreateOfficeCommandHandler(null);
        assertNotNull(obj);
    }
}