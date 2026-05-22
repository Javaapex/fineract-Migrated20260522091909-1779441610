package org.apache.fineract.command.test.sample.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DummyErrorCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DummyErrorCommand obj = new DummyErrorCommand();
        assertNotNull(obj);
    }
}