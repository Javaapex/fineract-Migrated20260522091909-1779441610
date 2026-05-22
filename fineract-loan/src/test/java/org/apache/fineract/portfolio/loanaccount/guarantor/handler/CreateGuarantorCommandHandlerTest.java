package org.apache.fineract.portfolio.loanaccount.guarantor.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateGuarantorCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateGuarantorCommandHandler obj = new CreateGuarantorCommandHandler(null);
        assertNotNull(obj);
    }
}