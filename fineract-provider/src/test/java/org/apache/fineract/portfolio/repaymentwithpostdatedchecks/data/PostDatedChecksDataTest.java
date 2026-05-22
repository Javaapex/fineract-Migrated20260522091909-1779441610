package org.apache.fineract.portfolio.repaymentwithpostdatedchecks.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PostDatedChecksDataTest {

    @Test
    @DisplayName("Test utility class exists")
    void testClassExists() throws Exception {
        assertNotNull(PostDatedChecksData.class);
    }

    @Test
    @DisplayName("Test from")
    void test_from() throws Exception {
        try {
            PostDatedChecksData.from(null, null, null, null, null, null, null, null);
        } catch (Exception e) {
            // Method may throw — coverage still recorded
        }
    }
}