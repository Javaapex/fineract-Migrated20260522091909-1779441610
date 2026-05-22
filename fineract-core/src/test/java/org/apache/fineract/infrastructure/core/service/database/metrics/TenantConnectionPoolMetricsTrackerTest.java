package org.apache.fineract.infrastructure.core.service.database.metrics;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TenantConnectionPoolMetricsTrackerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TenantConnectionPoolMetricsTracker obj = new TenantConnectionPoolMetricsTracker("test", "test", null, null);
        assertNotNull(obj);
    }
}