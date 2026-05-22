package org.apache.fineract.portfolio.tax.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateTaxComponentCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreateTaxComponentCommandHandler obj = new CreateTaxComponentCommandHandler();
        assertNotNull(obj);
    }
}