package org.apache.fineract.infrastructure.core.exceptionmapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JakartaOptimisticLockExceptionMapperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JakartaOptimisticLockExceptionMapper obj = new JakartaOptimisticLockExceptionMapper();
        assertNotNull(obj);
    }
}