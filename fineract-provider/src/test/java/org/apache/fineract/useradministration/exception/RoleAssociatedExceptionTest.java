package org.apache.fineract.useradministration.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RoleAssociatedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RoleAssociatedException obj = new RoleAssociatedException(null, null);
        assertNotNull(obj);
    }
}