package org.apache.fineract.infrastructure.core.exceptionmapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PlatformRequestBodyItemLimitValidationExceptionMapperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PlatformRequestBodyItemLimitValidationExceptionMapper obj = new PlatformRequestBodyItemLimitValidationExceptionMapper();
        assertNotNull(obj);
    }
}