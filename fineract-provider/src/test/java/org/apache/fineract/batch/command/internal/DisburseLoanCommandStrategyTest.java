package org.apache.fineract.batch.command.internal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DisburseLoanCommandStrategyTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DisburseLoanCommandStrategy obj = new DisburseLoanCommandStrategy();
        assertNotNull(obj);
    }
}