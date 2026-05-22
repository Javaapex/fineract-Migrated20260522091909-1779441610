package org.apache.fineract.cob.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsLockOwnerTest {

    @Test
    @DisplayName("Test SavingsLockOwner enum values")
    void testValues() throws Exception {
        SavingsLockOwner[] vals = SavingsLockOwner.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (SavingsLockOwner v : vals) {
            assertEquals(v, SavingsLockOwner.valueOf(v.name()));
        }
    }
}