package org.apache.fineract.infrastructure.core.exceptionmapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PlatformInternalServerExceptionMapperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PlatformInternalServerExceptionMapper obj = new PlatformInternalServerExceptionMapper();
        assertNotNull(obj);
    }
}