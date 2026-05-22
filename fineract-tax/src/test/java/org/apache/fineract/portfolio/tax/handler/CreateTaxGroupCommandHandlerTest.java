package org.apache.fineract.portfolio.tax.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateTaxGroupCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreateTaxGroupCommandHandler obj = new CreateTaxGroupCommandHandler();
        assertNotNull(obj);
    }
}