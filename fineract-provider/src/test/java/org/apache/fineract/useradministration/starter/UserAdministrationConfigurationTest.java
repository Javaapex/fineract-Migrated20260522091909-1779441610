package org.apache.fineract.useradministration.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UserAdministrationConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UserAdministrationConfiguration obj = new UserAdministrationConfiguration();
        assertNotNull(obj);
    }
}