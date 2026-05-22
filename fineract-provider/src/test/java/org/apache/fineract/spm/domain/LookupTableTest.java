package org.apache.fineract.spm.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LookupTableTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LookupTable obj = new LookupTable();
        assertNotNull(obj);
        obj.setSurvey(null);
        assertEquals(null, obj.getSurvey());
        obj.setKey("test");
        assertEquals("test", obj.getKey());
        obj.setDescription("test");
        assertEquals("test", obj.getDescription());
        obj.setValueFrom(1);
        assertEquals(1, obj.getValueFrom());
        obj.setValueTo(1);
        assertEquals(1, obj.getValueTo());
        obj.setScore(1.0);
        assertEquals(1.0, obj.getScore());
    }
}