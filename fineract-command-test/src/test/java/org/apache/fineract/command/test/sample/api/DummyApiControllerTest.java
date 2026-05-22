package org.apache.fineract.command.test.sample.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DummyApiControllerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DummyApiController obj = new DummyApiController();
        assertNotNull(obj);
    }
}