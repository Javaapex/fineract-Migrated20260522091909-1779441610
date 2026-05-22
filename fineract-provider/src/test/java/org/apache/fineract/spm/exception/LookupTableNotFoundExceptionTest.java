package org.apache.fineract.spm.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LookupTableNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LookupTableNotFoundException obj = new LookupTableNotFoundException(null);
        assertNotNull(obj);
    }
}