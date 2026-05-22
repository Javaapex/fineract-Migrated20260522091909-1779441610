package org.apache.fineract.infrastructure.event.business.domain.loan.product;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductCreateBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanProductCreateBusinessEvent obj = new LoanProductCreateBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}