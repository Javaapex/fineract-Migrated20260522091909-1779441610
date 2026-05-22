package org.apache.fineract.template.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplateUpdateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TemplateUpdateCommand obj = new TemplateUpdateCommand();
        assertNotNull(obj);
    }
}