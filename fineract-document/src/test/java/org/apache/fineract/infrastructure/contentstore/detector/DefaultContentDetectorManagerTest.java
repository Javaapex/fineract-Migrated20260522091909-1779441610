package org.apache.fineract.infrastructure.contentstore.detector;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DefaultContentDetectorManagerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DefaultContentDetectorManager obj = new DefaultContentDetectorManager();
        assertNotNull(obj);
    }
}