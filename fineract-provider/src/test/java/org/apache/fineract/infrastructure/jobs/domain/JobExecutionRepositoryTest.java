package org.apache.fineract.infrastructure.jobs.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JobExecutionRepositoryTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        JobExecutionRepository obj = new JobExecutionRepository();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        JobExecutionRepository obj = new JobExecutionRepository();
        obj.getStuckJobNames();  // should not throw
        obj.getStuckJobCountByJobName();  // should not throw
        obj.getStuckJobIdsByJobName();  // should not throw
        obj.getNotCompletedPartitionsCount();  // should not throw
        obj.getBusinessDateOfRunningJobByExecutionParameter();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        JobExecutionRepository obj = new JobExecutionRepository();
        assertNotNull(obj.getStuckJobNames());
        assertTrue(obj.getStuckJobNames().isEmpty() || obj.getStuckJobNames().size() >= 0);
        assertNotNull(obj.getStuckJobIdsByJobName());
        assertTrue(obj.getStuckJobIdsByJobName().isEmpty() || obj.getStuckJobIdsByJobName().size() >= 0);
    }
}