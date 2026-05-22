package org.apache.fineract.portfolio.loanorigination.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginatorTemplateDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanOriginatorTemplateData obj = new LoanOriginatorTemplateData();
        assertNotNull(obj);
    }
}