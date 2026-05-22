package org.apache.fineract.batch.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BatchApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BatchApiResource obj = new BatchApiResource();
        assertNotNull(obj);
    }
}