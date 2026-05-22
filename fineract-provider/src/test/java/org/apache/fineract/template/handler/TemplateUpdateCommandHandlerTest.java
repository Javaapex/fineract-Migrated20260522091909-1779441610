package org.apache.fineract.template.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplateUpdateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TemplateUpdateCommandHandler obj = new TemplateUpdateCommandHandler();
        assertNotNull(obj);
    }
}