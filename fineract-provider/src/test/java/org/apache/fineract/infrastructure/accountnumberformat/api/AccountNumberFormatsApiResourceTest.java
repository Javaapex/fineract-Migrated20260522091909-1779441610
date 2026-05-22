package org.apache.fineract.infrastructure.accountnumberformat.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountNumberFormatsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountNumberFormatsApiResource obj = new AccountNumberFormatsApiResource();
        assertNotNull(obj);
    }
}