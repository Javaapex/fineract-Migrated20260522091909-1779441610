package org.apache.fineract.batch.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ErrorInfoTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ErrorInfo obj = new ErrorInfo();
        assertNotNull(obj);
    }
}