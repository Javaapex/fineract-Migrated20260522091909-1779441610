package org.apache.fineract.command.test.sample.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DummyErrorResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DummyErrorResponse obj = new DummyErrorResponse();
        assertNotNull(obj);
    }
}