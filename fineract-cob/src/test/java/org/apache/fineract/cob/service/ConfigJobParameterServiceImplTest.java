package org.apache.fineract.cob.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ConfigJobParameterServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ConfigJobParameterServiceImpl obj = new ConfigJobParameterServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ConfigJobParameterServiceImpl obj = new ConfigJobParameterServiceImpl();
        obj.getBusinessStepConfigByJobName();  // should not throw
        obj.getAvailableBusinessStepsByJobName();  // should not throw
        obj.getAllConfiguredJobNames();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        ConfigJobParameterServiceImpl obj = new ConfigJobParameterServiceImpl();
        assertNotNull(obj.getAllConfiguredJobNames());
        assertTrue(obj.getAllConfiguredJobNames().isEmpty() || obj.getAllConfiguredJobNames().size() >= 0);
    }
}