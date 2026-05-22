package org.apache.fineract.infrastructure.openapi;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractOperationIdReaderTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FineractOperationIdReader obj = new FineractOperationIdReader();
        assertNotNull(obj);
    }
}