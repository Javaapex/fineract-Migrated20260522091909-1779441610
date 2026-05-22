package org.apache.fineract.investor.internal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InternalAPIForTestingTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InternalAPIForTesting obj = new InternalAPIForTesting();
        assertNotNull(obj);
    }
}