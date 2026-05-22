package org.apache.fineract.useradministration.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PermissionCantBeMakerCheckerableExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PermissionCantBeMakerCheckerableException obj = new PermissionCantBeMakerCheckerableException(null);
        assertNotNull(obj);
    }
}