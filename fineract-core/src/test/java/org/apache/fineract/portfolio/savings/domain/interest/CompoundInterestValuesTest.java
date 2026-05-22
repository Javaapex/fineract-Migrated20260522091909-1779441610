package org.apache.fineract.portfolio.savings.domain.interest;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CompoundInterestValuesTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CompoundInterestValues obj = new CompoundInterestValues(null, null);
        assertNotNull(obj);
        obj.getcompoundedInterest();
        obj.getuncompoundedInterest();
    }
}