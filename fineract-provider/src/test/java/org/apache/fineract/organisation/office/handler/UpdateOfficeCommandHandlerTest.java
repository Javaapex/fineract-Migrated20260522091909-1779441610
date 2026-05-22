package org.apache.fineract.organisation.office.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateOfficeCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateOfficeCommandHandler obj = new UpdateOfficeCommandHandler(null);
        assertNotNull(obj);
    }
}