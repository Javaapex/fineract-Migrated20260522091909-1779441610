package org.apache.fineract.investor.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnerDuplicateExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ExternalAssetOwnerDuplicateException obj = new ExternalAssetOwnerDuplicateException(null);
        assertNotNull(obj);
    }
}