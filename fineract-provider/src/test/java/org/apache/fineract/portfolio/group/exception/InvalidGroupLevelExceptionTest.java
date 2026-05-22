package org.apache.fineract.portfolio.group.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidGroupLevelExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidGroupLevelException obj = new InvalidGroupLevelException(null, null, null, null);
        assertNotNull(obj);
    }
}