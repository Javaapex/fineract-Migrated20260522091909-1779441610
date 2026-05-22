package org.apache.fineract.spm.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LookupTableEntryTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LookupTableEntry obj = new LookupTableEntry();
        assertNotNull(obj);
        obj.setValueFrom(1);
        assertEquals(1, obj.getValueFrom());
        obj.setValueTo(1);
        assertEquals(1, obj.getValueTo());
        obj.setScore(1.0);
        assertEquals(1.0, obj.getScore());
    }
}