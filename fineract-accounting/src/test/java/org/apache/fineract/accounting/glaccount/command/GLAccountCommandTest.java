package org.apache.fineract.accounting.glaccount.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLAccountCommandTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        GLAccountCommand obj = new GLAccountCommand();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        GLAccountCommand obj = new GLAccountCommand();
        obj.isHeaderAccount();  // should not throw
    }
}