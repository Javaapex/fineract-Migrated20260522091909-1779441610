package org.apache.fineract.batch.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BatchApiResourceSwaggerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BatchApiResourceSwagger obj = new BatchApiResourceSwagger();
        assertNotNull(obj);
    }
}