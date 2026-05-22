package org.apache.fineract.adhocquery.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateAdHocCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateAdHocCommandHandler obj = new CreateAdHocCommandHandler(null);
        assertNotNull(obj);
    }
}