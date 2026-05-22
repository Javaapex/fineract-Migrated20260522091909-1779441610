package org.apache.fineract.infrastructure.accountnumberformat.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountNumberFormatRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountNumberFormatRepositoryWrapper obj = new AccountNumberFormatRepositoryWrapper(null);
        assertNotNull(obj);
    }
}