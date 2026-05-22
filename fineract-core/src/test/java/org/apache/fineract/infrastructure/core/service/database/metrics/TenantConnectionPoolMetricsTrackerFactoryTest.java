package org.apache.fineract.infrastructure.core.service.database.metrics;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TenantConnectionPoolMetricsTrackerFactoryTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TenantConnectionPoolMetricsTrackerFactory obj = new TenantConnectionPoolMetricsTrackerFactory();
        assertNotNull(obj);
    }
}