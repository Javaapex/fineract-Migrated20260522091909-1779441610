package org.apache.fineract.infrastructure.event.external.service.serialization.serializer.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountsStayedLockedBusinessEventSerializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsAccountsStayedLockedBusinessEventSerializer obj = new SavingsAccountsStayedLockedBusinessEventSerializer();
        assertNotNull(obj);
    }
}