package org.apache.fineract.portfolio.delinquency.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanInstallmentDelinquencyTagTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanInstallmentDelinquencyTag obj = new LoanInstallmentDelinquencyTag(null, null, null, null, null, null, java.math.BigDecimal.ONE);
        assertNotNull(obj);
    }
}