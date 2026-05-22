package org.apache.fineract.template.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplateTypeTest {

    @Test
    @DisplayName("Test TemplateType enum values")
    void testValues() throws Exception {
        TemplateType[] vals = TemplateType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (TemplateType v : vals) {
            assertEquals(v, TemplateType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getId")
    void test_getId() throws Exception {
        for (TemplateType v : TemplateType.values()) {
            assertNotNull(v.getId());
        }
    }

    @Test
    @DisplayName("Test getName")
    void test_getName() throws Exception {
        for (TemplateType v : TemplateType.values()) {
            assertNotNull(v.getName());
        }
    }
}