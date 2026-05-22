package org.apache.fineract.infrastructure.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UnrecognizedQueryParamExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UnrecognizedQueryParamException obj = new UnrecognizedQueryParamException(null, null, null);
        assertNotNull(obj);
        obj.getQueryParamKey();
        obj.getQueryParamValue();
        obj.getSupportedParams();
    }
}