package org.apache.fineract.command.test.sample.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DummyCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DummyCommandHandler obj = new DummyCommandHandler();
        assertNotNull(obj);
    }
}