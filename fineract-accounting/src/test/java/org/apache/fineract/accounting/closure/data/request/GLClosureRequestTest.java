package org.apache.fineract.accounting.closure.data.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLClosureRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GLClosureRequest obj = new GLClosureRequest();
        assertNotNull(obj);
    }
}