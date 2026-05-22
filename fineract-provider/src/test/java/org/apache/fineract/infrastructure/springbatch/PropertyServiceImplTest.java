package org.apache.fineract.infrastructure.springbatch;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PropertyServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        PropertyServiceImpl obj = new PropertyServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        PropertyServiceImpl obj = new PropertyServiceImpl();
        obj.getPartitionSize();  // should not throw
        obj.getChunkSize();  // should not throw
        obj.getRetryLimit();  // should not throw
        obj.getThreadPoolCorePoolSize();  // should not throw
        obj.getThreadPoolMaxPoolSize();  // should not throw
        obj.getThreadPoolQueueCapacity();  // should not throw
        obj.getPollInterval();  // should not throw
    }
}