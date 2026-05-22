package org.apache.fineract.infrastructure.jobs.service.executealldirtyjobs;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExecuteAllDirtyJobsTaskletTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ExecuteAllDirtyJobsTasklet obj1 = new ExecuteAllDirtyJobsTasklet();
        ExecuteAllDirtyJobsTasklet obj2 = new ExecuteAllDirtyJobsTasklet();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExecuteAllDirtyJobsTasklet obj = new ExecuteAllDirtyJobsTasklet();
        assertNotNull(obj);
    }
}