package org.apache.fineract.template.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplateDeleteCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TemplateDeleteCommand obj = new TemplateDeleteCommand();
        assertNotNull(obj);
    }
}