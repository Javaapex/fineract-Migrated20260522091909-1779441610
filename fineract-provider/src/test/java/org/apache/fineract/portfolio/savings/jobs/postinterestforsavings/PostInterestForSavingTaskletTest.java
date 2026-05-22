package org.apache.fineract.portfolio.savings.jobs.postinterestforsavings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PostInterestForSavingTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PostInterestForSavingTasklet obj = new PostInterestForSavingTasklet();
        assertNotNull(obj);
    }
}