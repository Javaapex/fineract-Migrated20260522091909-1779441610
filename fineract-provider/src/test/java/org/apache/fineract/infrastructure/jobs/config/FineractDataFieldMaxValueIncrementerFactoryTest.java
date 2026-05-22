package org.apache.fineract.infrastructure.jobs.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractDataFieldMaxValueIncrementerFactoryTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        FineractDataFieldMaxValueIncrementerFactory obj = new FineractDataFieldMaxValueIncrementerFactory();
        assertNotNull(obj);
        obj.setIncrementerColumnName("test");
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        FineractDataFieldMaxValueIncrementerFactory obj = new FineractDataFieldMaxValueIncrementerFactory();
        obj.getIncrementer();  // should not throw
        obj.isSupportedIncrementerType();  // should not throw
        obj.getSupportedIncrementerTypes();  // should not throw
    }
}