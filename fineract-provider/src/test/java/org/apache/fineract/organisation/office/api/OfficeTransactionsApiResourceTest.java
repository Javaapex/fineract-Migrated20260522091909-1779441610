package org.apache.fineract.organisation.office.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OfficeTransactionsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        OfficeTransactionsApiResource obj = new OfficeTransactionsApiResource();
        assertNotNull(obj);
    }
}