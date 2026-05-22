package org.apache.fineract.command.test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandBaseTestTest {

    @Test
    @DisplayName("Test abstract class exists")
    void testClassExists() throws Exception {
        assertNotNull(CommandBaseTest.class);
    }
}
