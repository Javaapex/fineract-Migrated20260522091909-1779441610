package org.apache.fineract.organisation.office.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OfficeTransactionCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(OfficeTransactionCommandFromApiJsonDeserializer.class);
        assertNotNull(OfficeTransactionCommandFromApiJsonDeserializer.FROM_OFFICE_ID);
        assertNotNull(OfficeTransactionCommandFromApiJsonDeserializer.TO_OFFICE_ID);
        assertNotNull(OfficeTransactionCommandFromApiJsonDeserializer.TRANSACTION_DATE);
        assertNotNull(OfficeTransactionCommandFromApiJsonDeserializer.CURRENCY_CODE);
        assertNotNull(OfficeTransactionCommandFromApiJsonDeserializer.TRANSACTION_AMOUNT);
        assertNotNull(OfficeTransactionCommandFromApiJsonDeserializer.DESCRIPTION);
        assertNotNull(OfficeTransactionCommandFromApiJsonDeserializer.LOCALE);
        assertNotNull(OfficeTransactionCommandFromApiJsonDeserializer.DATE_FORMAT);
        assertNotNull(OfficeTransactionCommandFromApiJsonDeserializer.SUPPORTED_PARAMETERS);
    }
}