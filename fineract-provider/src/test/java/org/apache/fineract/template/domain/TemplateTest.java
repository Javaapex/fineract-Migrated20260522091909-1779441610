package org.apache.fineract.template.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplateTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        Template obj = new Template();
        assertNotNull(obj);
    }
}