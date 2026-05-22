package org.apache.fineract.spm.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SpmConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SpmConfiguration obj = new SpmConfiguration();
        assertNotNull(obj);
    }
}