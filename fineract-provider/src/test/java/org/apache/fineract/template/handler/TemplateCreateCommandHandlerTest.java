package org.apache.fineract.template.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplateCreateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TemplateCreateCommandHandler obj = new TemplateCreateCommandHandler();
        assertNotNull(obj);
    }
}