package org.apache.fineract.infrastructure.contentstore.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DefaultContentPathRandomizerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DefaultContentPathRandomizer obj = new DefaultContentPathRandomizer();
        assertNotNull(obj);
    }
}