package org.apache.fineract.infrastructure.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PlatformDataIntegrityExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PlatformDataIntegrityException obj = new PlatformDataIntegrityException(null, null, null);
        assertNotNull(obj);
        obj.getParameterName();
    }
}