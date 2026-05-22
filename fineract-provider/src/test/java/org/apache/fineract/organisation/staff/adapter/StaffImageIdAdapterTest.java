package org.apache.fineract.organisation.staff.adapter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffImageIdAdapterTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        StaffImageIdAdapter obj = new StaffImageIdAdapter();
        assertNotNull(obj);
        obj.set("test");
        assertEquals("test", obj.get());
    }
}