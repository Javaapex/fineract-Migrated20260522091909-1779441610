package org.apache.fineract.adhocquery.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteAdHocCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteAdHocCommandHandler obj = new DeleteAdHocCommandHandler(null);
        assertNotNull(obj);
    }
}