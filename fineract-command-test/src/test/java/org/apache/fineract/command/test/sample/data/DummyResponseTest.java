package org.apache.fineract.command.test.sample.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DummyResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DummyResponse obj = new DummyResponse();
        assertNotNull(obj);
    }
}