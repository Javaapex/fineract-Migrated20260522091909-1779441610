package org.apache.fineract.cob.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class COBPartitionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        COBPartition obj = new COBPartition();
        assertNotNull(obj);
    }
}