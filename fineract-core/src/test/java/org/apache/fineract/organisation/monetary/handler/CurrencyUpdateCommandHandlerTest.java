package org.apache.fineract.organisation.monetary.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CurrencyUpdateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CurrencyUpdateCommandHandler obj = new CurrencyUpdateCommandHandler();
        assertNotNull(obj);
    }
}