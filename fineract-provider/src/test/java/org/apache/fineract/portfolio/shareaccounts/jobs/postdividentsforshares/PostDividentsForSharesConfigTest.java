package org.apache.fineract.portfolio.shareaccounts.jobs.postdividentsforshares;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PostDividentsForSharesConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PostDividentsForSharesConfig obj = new PostDividentsForSharesConfig();
        assertNotNull(obj);
    }
}