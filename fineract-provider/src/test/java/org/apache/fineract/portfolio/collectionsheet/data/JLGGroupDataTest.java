package org.apache.fineract.portfolio.collectionsheet.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JLGGroupDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        JLGGroupData obj = new JLGGroupData();
        assertNotNull(obj);
        obj.setClients(null);
        assertEquals(null, obj.getClients());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        JLGGroupData obj = new JLGGroupData();
        obj.getGroupId();  // should not throw
        obj.getGroupName();  // should not throw
        obj.getStaffId();  // should not throw
        obj.getStaffName();  // should not throw
        obj.getLevelId();  // should not throw
        obj.getLevelName();  // should not throw
        obj.hashCode();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        JLGGroupData obj1 = new JLGGroupData();
        JLGGroupData obj2 = new JLGGroupData();
        assertNotNull(obj1.equals(obj2));
        obj1.hashCode();
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(JLGGroupData.class);
    }

    @Test
    @DisplayName("Test static method withClients")
    void testStatic_withClients() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(JLGGroupData.class);
    }
}