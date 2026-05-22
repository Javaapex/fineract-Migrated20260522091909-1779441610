package org.apache.fineract.organisation.monetary.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CurrencyUpdateResponseTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CurrencyUpdateResponse obj = new CurrencyUpdateResponse();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CurrencyUpdateResponse obj = new CurrencyUpdateResponse();
        obj.getChanges();  // should not throw
    }
}