package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ResolveLoanCOBCustomJobParametersTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ResolveLoanCOBCustomJobParametersTasklet obj = new ResolveLoanCOBCustomJobParametersTasklet();
        assertNotNull(obj);
    }
}