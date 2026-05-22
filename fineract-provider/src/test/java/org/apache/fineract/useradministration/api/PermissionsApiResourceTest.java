package org.apache.fineract.useradministration.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PermissionsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PermissionsApiResource obj = new PermissionsApiResource();
        assertNotNull(obj);
    }
}