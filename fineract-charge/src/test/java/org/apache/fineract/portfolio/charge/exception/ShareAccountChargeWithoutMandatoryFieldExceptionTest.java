package org.apache.fineract.portfolio.charge.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountChargeWithoutMandatoryFieldExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareAccountChargeWithoutMandatoryFieldException obj = new ShareAccountChargeWithoutMandatoryFieldException(null, null, null, null);
        assertNotNull(obj);
    }
}