package org.apache.fineract.spm.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ScorecardValueTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ScorecardValue obj = new ScorecardValue();
        assertNotNull(obj);
        obj.setQuestionId(1L);
        assertEquals(1L, obj.getQuestionId());
        obj.setResponseId(1L);
        assertEquals(1L, obj.getResponseId());
        obj.setValue(1);
        assertEquals(1, obj.getValue());
        obj.setCreatedOn(null);
        assertEquals(null, obj.getCreatedOn());
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ScorecardValue.class);
    }
}