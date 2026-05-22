package org.apache.fineract.template.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TemplateMapperTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        TemplateMapper obj = new TemplateMapper();
        assertNotNull(obj);
        obj.setMapperorder(null);
        assertEquals(null, obj.getMapperorder());
        obj.setMapperkey(null);
        assertEquals(null, obj.getMapperkey());
        obj.setMappervalue(null);
        assertEquals(null, obj.getMappervalue());
    }
}