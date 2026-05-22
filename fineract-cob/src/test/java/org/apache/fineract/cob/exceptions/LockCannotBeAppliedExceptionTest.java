package org.apache.fineract.cob.exceptions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LockCannotBeAppliedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LockCannotBeAppliedException obj = new LockCannotBeAppliedException("test", null);
        assertNotNull(obj);
    }
}