package org.apache.fineract.interoperation.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteroperationConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InteroperationConfiguration obj = new InteroperationConfiguration();
        assertNotNull(obj);
    }
}