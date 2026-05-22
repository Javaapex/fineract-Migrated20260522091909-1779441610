package org.apache.fineract.cob.exceptions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LockedReadExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LockedReadException obj = new LockedReadException(1L, null);
        assertNotNull(obj);
        obj.getId();
    }
}