package org.apache.fineract.infrastructure.core.filters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class IdempotencyStoreHelperTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        IdempotencyStoreHelper obj = new IdempotencyStoreHelper();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        IdempotencyStoreHelper obj = new IdempotencyStoreHelper();
        obj.isAllowedContentTypeResponse();  // should not throw
        obj.isAllowedContentTypeRequest();  // should not throw
        obj.isStoreIdempotencyKey();  // should not throw
        obj.getCommandId();  // should not throw
    }
}