package org.apache.fineract.infrastructure.businessdate.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessDateUpdateHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BusinessDateUpdateHandler obj = new BusinessDateUpdateHandler();
        assertNotNull(obj);
    }
}