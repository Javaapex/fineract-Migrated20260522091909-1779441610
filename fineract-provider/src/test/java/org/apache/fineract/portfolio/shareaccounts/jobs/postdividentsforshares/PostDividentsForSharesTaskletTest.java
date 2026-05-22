package org.apache.fineract.portfolio.shareaccounts.jobs.postdividentsforshares;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PostDividentsForSharesTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PostDividentsForSharesTasklet obj = new PostDividentsForSharesTasklet();
        assertNotNull(obj);
    }
}