package org.apache.fineract.accounting.rule.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateAccountingRuleCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreateAccountingRuleCommandHandler obj = new CreateAccountingRuleCommandHandler();
        assertNotNull(obj);
    }
}