package org.apache.fineract.portfolio.loanaccount.api.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReAgePreviewRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ReAgePreviewRequest obj = new ReAgePreviewRequest();
        assertNotNull(obj);
    }
}