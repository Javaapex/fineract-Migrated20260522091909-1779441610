package org.apache.fineract.batch.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BatchRequestJsonHelperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BatchRequestJsonHelper obj = new BatchRequestJsonHelper();
        assertNotNull(obj);
    }
}