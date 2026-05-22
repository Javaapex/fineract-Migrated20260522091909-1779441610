package org.apache.fineract.infrastructure.creditbureau.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AddCreditBureauConfigurationDataCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AddCreditBureauConfigurationDataCommandHandler obj = new AddCreditBureauConfigurationDataCommandHandler(null);
        assertNotNull(obj);
    }
}