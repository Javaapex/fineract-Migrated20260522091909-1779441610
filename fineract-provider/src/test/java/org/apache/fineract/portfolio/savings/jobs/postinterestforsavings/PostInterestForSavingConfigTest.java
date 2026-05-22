package org.apache.fineract.portfolio.savings.jobs.postinterestforsavings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PostInterestForSavingConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PostInterestForSavingConfig obj = new PostInterestForSavingConfig();
        assertNotNull(obj);
    }
}