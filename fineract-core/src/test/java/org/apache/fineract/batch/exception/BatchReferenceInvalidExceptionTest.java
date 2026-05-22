package org.apache.fineract.batch.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BatchReferenceInvalidExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BatchReferenceInvalidException obj = new BatchReferenceInvalidException();
        assertNotNull(obj);
    }
}