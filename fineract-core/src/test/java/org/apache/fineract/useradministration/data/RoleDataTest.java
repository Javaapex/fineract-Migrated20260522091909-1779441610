package org.apache.fineract.useradministration.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RoleDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RoleData obj = new RoleData(null, null, null, null);
        assertNotNull(obj);
        obj.hashCode();
        obj.getId();
        obj.getName();
    }
}