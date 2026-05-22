package org.apache.fineract.infrastructure.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MultiExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        MultiException obj = new MultiException("test", new java.util.ArrayList<>());
        assertNotNull(obj);
        obj.getCauses();
        obj.getMessage();
    }
}