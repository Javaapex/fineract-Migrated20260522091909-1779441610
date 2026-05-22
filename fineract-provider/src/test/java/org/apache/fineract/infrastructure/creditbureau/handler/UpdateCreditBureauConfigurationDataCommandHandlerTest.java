package org.apache.fineract.infrastructure.creditbureau.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateCreditBureauConfigurationDataCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateCreditBureauConfigurationDataCommandHandler obj = new UpdateCreditBureauConfigurationDataCommandHandler(null);
        assertNotNull(obj);
    }
}