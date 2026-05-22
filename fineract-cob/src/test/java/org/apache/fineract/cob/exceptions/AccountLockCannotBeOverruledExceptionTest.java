package org.apache.fineract.cob.exceptions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountLockCannotBeOverruledExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountLockCannotBeOverruledException obj = new AccountLockCannotBeOverruledException("test");
        assertNotNull(obj);
    }
}