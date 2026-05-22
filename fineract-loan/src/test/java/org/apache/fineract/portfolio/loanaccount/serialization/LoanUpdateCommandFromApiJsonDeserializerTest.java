package org.apache.fineract.portfolio.loanaccount.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanUpdateCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(LoanUpdateCommandFromApiJsonDeserializer.class);
        assertNotNull(LoanUpdateCommandFromApiJsonDeserializer.UNASSIGNED_DATE);
        assertNotNull(LoanUpdateCommandFromApiJsonDeserializer.LOCALE);
        assertNotNull(LoanUpdateCommandFromApiJsonDeserializer.DATE_FORMAT);
        assertNotNull(LoanUpdateCommandFromApiJsonDeserializer.SUPPORTED_PARAMETERS);
    }
}