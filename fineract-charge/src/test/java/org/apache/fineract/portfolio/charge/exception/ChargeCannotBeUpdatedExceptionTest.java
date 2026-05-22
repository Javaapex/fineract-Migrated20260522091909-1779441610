package org.apache.fineract.portfolio.charge.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeCannotBeUpdatedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ChargeCannotBeUpdatedException obj = new ChargeCannotBeUpdatedException(null, null, null);
        assertNotNull(obj);
    }
}