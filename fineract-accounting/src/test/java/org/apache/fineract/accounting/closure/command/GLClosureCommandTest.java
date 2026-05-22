package org.apache.fineract.accounting.closure.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLClosureCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GLClosureCommand obj = new GLClosureCommand();
        assertNotNull(obj);
    }
}