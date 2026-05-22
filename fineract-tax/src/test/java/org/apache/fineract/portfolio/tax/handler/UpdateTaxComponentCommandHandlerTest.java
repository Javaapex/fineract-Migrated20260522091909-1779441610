package org.apache.fineract.portfolio.tax.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateTaxComponentCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateTaxComponentCommandHandler obj = new UpdateTaxComponentCommandHandler();
        assertNotNull(obj);
    }
}