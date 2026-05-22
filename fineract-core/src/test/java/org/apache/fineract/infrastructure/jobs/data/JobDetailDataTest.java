package org.apache.fineract.infrastructure.jobs.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JobDetailDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JobDetailData obj = new JobDetailData(1L, "test", "test", new java.util.Date(), "test", "test", true, true, 1L, new java.util.Date(), new java.util.Date(), "test", "test", "test", "test");
        assertNotNull(obj);
    }
}