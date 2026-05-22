package org.apache.fineract.infrastructure.core.component;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FetcherRuleTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FetcherRule obj = new FetcherRule();
        assertNotNull(obj);
    }
}