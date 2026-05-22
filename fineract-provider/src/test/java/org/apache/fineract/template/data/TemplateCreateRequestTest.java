package org.apache.fineract.template.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplateCreateRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TemplateCreateRequest obj = new TemplateCreateRequest();
        assertNotNull(obj);
    }
}