package org.apache.fineract.adhocquery.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateAdHocCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateAdHocCommandHandler obj = new UpdateAdHocCommandHandler(null);
        assertNotNull(obj);
    }
}