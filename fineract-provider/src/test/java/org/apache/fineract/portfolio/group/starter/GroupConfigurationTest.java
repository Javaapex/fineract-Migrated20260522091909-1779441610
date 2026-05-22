package org.apache.fineract.portfolio.group.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GroupConfiguration obj = new GroupConfiguration();
        assertNotNull(obj);
    }
}