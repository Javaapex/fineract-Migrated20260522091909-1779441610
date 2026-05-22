package org.apache.fineract.investor.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalTransferStatusTest {

    @Test
    @DisplayName("Test ExternalTransferStatus enum values")
    void testValues() throws Exception {
        ExternalTransferStatus[] vals = ExternalTransferStatus.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ExternalTransferStatus v : vals) {
            assertEquals(v, ExternalTransferStatus.valueOf(v.name()));
        }
    }
}