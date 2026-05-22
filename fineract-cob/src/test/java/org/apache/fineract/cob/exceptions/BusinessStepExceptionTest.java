package org.apache.fineract.cob.exceptions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessStepExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        BusinessStepException obj = new BusinessStepException("test");
        assertNotNull(obj);
    }
}