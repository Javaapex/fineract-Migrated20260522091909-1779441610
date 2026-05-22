package org.apache.fineract.cob.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LockOwnerTest {

    @Test
    @DisplayName("Test LockOwner enum values")
    void testValues() throws Exception {
        LockOwner[] vals = LockOwner.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LockOwner v : vals) {
            assertEquals(v, LockOwner.valueOf(v.name()));
        }
    }
}