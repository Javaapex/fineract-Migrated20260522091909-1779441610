package org.apache.fineract.command.test.sample.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DefaultDummyServiceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DefaultDummyService obj = new DefaultDummyService();
        assertNotNull(obj);
    }
}