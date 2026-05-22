package org.apache.fineract.cob.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ConfigureBusinessStepApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ConfigureBusinessStepApiResource obj = new ConfigureBusinessStepApiResource();
        assertNotNull(obj);
    }
}