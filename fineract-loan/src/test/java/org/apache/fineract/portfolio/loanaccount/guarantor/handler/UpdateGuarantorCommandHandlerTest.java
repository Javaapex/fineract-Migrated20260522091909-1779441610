package org.apache.fineract.portfolio.loanaccount.guarantor.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateGuarantorCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateGuarantorCommandHandler obj = new UpdateGuarantorCommandHandler(null);
        assertNotNull(obj);
    }
}