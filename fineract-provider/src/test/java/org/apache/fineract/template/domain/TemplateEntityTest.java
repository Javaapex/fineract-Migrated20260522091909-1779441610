package org.apache.fineract.template.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplateEntityTest {

    @Test
    @DisplayName("Test TemplateEntity enum values")
    void testValues() throws Exception {
        TemplateEntity[] vals = TemplateEntity.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (TemplateEntity v : vals) {
            assertEquals(v, TemplateEntity.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getName")
    void test_getName() throws Exception {
        for (TemplateEntity v : TemplateEntity.values()) {
            assertNotNull(v.getName());
        }
    }

    @Test
    @DisplayName("Test getId")
    void test_getId() throws Exception {
        for (TemplateEntity v : TemplateEntity.values()) {
            assertNotNull(v.getId());
        }
    }
}