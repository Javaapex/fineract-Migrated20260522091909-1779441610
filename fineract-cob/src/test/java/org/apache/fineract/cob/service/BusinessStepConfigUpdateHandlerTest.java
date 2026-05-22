package org.apache.fineract.cob.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessStepConfigUpdateHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BusinessStepConfigUpdateHandler obj = new BusinessStepConfigUpdateHandler();
        assertNotNull(obj);
    }
}