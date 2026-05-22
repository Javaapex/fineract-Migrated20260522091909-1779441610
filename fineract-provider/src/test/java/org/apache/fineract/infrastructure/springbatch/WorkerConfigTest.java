package org.apache.fineract.infrastructure.springbatch;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkerConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkerConfig obj = new WorkerConfig();
        assertNotNull(obj);
    }
}