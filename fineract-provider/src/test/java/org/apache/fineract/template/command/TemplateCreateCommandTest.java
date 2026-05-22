package org.apache.fineract.template.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplateCreateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TemplateCreateCommand obj = new TemplateCreateCommand();
        assertNotNull(obj);
    }
}