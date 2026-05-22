package org.apache.fineract.infrastructure.accountnumberformat.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountNumberFormatTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        AccountNumberFormat obj = new AccountNumberFormat();
        assertNotNull(obj);
        obj.setAccountType(null);
        assertEquals(null, obj.getAccountType());
        obj.setPrefix(null);
        obj.setPrefixCharacter("test");
        assertEquals("test", obj.getPrefixCharacter());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        AccountNumberFormat obj = new AccountNumberFormat();
        obj.getAccountTypeEnum();  // should not throw
        obj.getPrefixEnum();  // should not throw
    }
}