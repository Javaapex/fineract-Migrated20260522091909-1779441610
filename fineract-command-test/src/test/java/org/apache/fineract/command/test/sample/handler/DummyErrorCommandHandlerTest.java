package org.apache.fineract.command.test.sample.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DummyErrorCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DummyErrorCommandHandler obj = new DummyErrorCommandHandler();
        assertNotNull(obj);
    }
}