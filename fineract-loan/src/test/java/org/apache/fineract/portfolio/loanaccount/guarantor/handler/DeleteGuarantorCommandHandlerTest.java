package org.apache.fineract.portfolio.loanaccount.guarantor.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteGuarantorCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteGuarantorCommandHandler obj = new DeleteGuarantorCommandHandler(null);
        assertNotNull(obj);
    }
}