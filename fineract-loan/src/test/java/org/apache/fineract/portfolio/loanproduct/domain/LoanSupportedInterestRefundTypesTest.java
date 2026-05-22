package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanSupportedInterestRefundTypesTest {

    @Test
    @DisplayName("Test LoanSupportedInterestRefundTypes enum values")
    void testValues() throws Exception {
        LoanSupportedInterestRefundTypes[] vals = LoanSupportedInterestRefundTypes.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanSupportedInterestRefundTypes v : vals) {
            assertEquals(v, LoanSupportedInterestRefundTypes.valueOf(v.name()));
        }
    }
}