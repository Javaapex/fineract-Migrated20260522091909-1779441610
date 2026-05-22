package org.apache.fineract.investor.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalTransferSubStatusTest {

    @Test
    @DisplayName("Test ExternalTransferSubStatus enum values")
    void testValues() throws Exception {
        ExternalTransferSubStatus[] vals = ExternalTransferSubStatus.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ExternalTransferSubStatus v : vals) {
            assertEquals(v, ExternalTransferSubStatus.valueOf(v.name()));
        }
    }
}