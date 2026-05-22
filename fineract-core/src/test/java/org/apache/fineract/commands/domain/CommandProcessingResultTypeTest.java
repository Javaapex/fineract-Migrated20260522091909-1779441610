package org.apache.fineract.commands.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandProcessingResultTypeTest {

    @Test
    @DisplayName("Test CommandProcessingResultType enum values")
    void testValues() throws Exception {
        CommandProcessingResultType[] vals = CommandProcessingResultType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (CommandProcessingResultType v : vals) {
            assertEquals(v, CommandProcessingResultType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (CommandProcessingResultType v : CommandProcessingResultType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isProcessed")
    void test_isProcessed() throws Exception {
        for (CommandProcessingResultType v : CommandProcessingResultType.values()) {
            assertNotNull(v.isProcessed());
        }
    }

    @Test
    @DisplayName("Test isAwaitingApproval")
    void test_isAwaitingApproval() throws Exception {
        for (CommandProcessingResultType v : CommandProcessingResultType.values()) {
            assertNotNull(v.isAwaitingApproval());
        }
    }

    @Test
    @DisplayName("Test isRejected")
    void test_isRejected() throws Exception {
        for (CommandProcessingResultType v : CommandProcessingResultType.values()) {
            assertNotNull(v.isRejected());
        }
    }
}