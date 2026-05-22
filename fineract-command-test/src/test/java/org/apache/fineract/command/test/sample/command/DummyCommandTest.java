package org.apache.fineract.command.test.sample.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DummyCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DummyCommand obj = new DummyCommand();
        assertNotNull(obj);
    }
}