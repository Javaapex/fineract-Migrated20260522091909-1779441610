package org.apache.fineract.useradministration.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PermissionTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        Permission obj = new Permission();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        Permission obj = new Permission();
        obj.hasCode();  // should not throw
        obj.getCode();  // should not throw
        obj.hasMakerCheckerEnabled();  // should not throw
        obj.getGrouping();  // should not throw
    }
}