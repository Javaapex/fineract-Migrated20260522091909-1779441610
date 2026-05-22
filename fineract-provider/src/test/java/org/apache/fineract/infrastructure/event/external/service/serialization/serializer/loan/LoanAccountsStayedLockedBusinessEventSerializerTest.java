package org.apache.fineract.infrastructure.event.external.service.serialization.serializer.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanAccountsStayedLockedBusinessEventSerializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanAccountsStayedLockedBusinessEventSerializer obj = new LoanAccountsStayedLockedBusinessEventSerializer();
        assertNotNull(obj);
    }
}