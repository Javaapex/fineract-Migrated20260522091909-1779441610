package org.apache.fineract.accounting.closure.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLClosureTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GLClosure obj = new GLClosure(null, null, null);
        assertNotNull(obj);
    }
}