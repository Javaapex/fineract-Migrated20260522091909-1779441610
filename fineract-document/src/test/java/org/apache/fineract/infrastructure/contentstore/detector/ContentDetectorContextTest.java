package org.apache.fineract.infrastructure.contentstore.detector;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ContentDetectorContextTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ContentDetectorContext obj = new ContentDetectorContext();
        assertNotNull(obj);
    }
}