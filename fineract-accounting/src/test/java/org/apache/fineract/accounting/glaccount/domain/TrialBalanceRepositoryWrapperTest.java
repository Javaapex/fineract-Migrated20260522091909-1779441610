package org.apache.fineract.accounting.glaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TrialBalanceRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TrialBalanceRepositoryWrapper obj = new TrialBalanceRepositoryWrapper(null);
        assertNotNull(obj);
    }
}