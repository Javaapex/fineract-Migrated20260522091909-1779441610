package org.apache.fineract.infrastructure.jobs.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StuckJobExecutorServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StuckJobExecutorServiceImpl obj = new StuckJobExecutorServiceImpl();
        assertNotNull(obj);
    }
}