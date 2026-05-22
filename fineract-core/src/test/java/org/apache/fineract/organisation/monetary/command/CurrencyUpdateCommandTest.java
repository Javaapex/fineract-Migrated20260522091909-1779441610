package org.apache.fineract.organisation.monetary.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CurrencyUpdateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CurrencyUpdateCommand obj = new CurrencyUpdateCommand();
        assertNotNull(obj);
    }
}