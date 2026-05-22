package org.apache.fineract.infrastructure.jobs.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InlineJobTypeTest {

    @Test
    @DisplayName("Test InlineJobType enum values")
    void testValues() throws Exception {
        InlineJobType[] vals = InlineJobType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (InlineJobType v : vals) {
            assertEquals(v, InlineJobType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getInlineJobType")
    void test_getInlineJobType() throws Exception {
        for (InlineJobType v : InlineJobType.values()) {
            assertNotNull(v.getInlineJobType());
        }
    }
}