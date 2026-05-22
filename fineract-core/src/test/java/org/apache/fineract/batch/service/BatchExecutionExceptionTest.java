package org.apache.fineract.batch.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BatchExecutionExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        BatchExecutionException obj = new BatchExecutionException(null, null);
        assertNotNull(obj);
    }
}