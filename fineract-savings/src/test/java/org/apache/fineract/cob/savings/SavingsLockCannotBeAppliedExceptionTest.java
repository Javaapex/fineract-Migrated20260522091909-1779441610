package org.apache.fineract.cob.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsLockCannotBeAppliedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsLockCannotBeAppliedException obj = new SavingsLockCannotBeAppliedException("test", null);
        assertNotNull(obj);
    }
}