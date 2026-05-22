package org.apache.fineract.template.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplateUpdateResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TemplateUpdateResponse obj = new TemplateUpdateResponse();
        assertNotNull(obj);
    }
}