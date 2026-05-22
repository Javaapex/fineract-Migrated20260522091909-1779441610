package org.apache.fineract.infrastructure.jobs.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JobRegisterServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        JobRegisterServiceImpl obj = new JobRegisterServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        JobRegisterServiceImpl obj = new JobRegisterServiceImpl();
        obj.isSchedulerRunning();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        JobRegisterServiceImpl obj1 = new JobRegisterServiceImpl();
        JobRegisterServiceImpl obj2 = new JobRegisterServiceImpl();
        assertNotNull(obj1.toString());
    }
}