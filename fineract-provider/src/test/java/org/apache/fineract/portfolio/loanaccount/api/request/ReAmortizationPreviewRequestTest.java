package org.apache.fineract.portfolio.loanaccount.api.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReAmortizationPreviewRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ReAmortizationPreviewRequest obj = new ReAmortizationPreviewRequest();
        assertNotNull(obj);
    }
}