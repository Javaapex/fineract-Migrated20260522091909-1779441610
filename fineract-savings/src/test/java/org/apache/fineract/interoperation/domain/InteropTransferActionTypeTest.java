package org.apache.fineract.interoperation.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropTransferActionTypeTest {

    @Test
    @DisplayName("Test InteropTransferActionType enum values")
    void testValues() throws Exception {
        InteropTransferActionType[] vals = InteropTransferActionType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (InteropTransferActionType v : vals) {
            assertEquals(v, InteropTransferActionType.valueOf(v.name()));
        }
    }
}