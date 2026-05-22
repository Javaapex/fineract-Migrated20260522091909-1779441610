package org.apache.fineract.core.exceptionmapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BusinessStepNotBelongsToJobExceptionMapperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BusinessStepNotBelongsToJobExceptionMapper obj = new BusinessStepNotBelongsToJobExceptionMapper();
        assertNotNull(obj);
    }
}