package org.apache.fineract.cob.exceptions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessStepNotBelongsToJobExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BusinessStepNotBelongsToJobException obj = new BusinessStepNotBelongsToJobException();
        assertNotNull(obj);
    }
}