package org.apache.fineract.investor.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalAssetOwnerNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ExternalAssetOwnerNotFoundException obj = new ExternalAssetOwnerNotFoundException(null);
        assertNotNull(obj);
    }
}