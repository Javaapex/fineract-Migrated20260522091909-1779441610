package org.apache.fineract.batch.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BatchRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BatchRequest obj = new BatchRequest();
        assertNotNull(obj);
    }
}