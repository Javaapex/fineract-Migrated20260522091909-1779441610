package org.apache.fineract.infrastructure.core.filters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class IdempotencyStoreBatchFilterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        IdempotencyStoreBatchFilter obj = new IdempotencyStoreBatchFilter();
        assertNotNull(obj);
    }
}