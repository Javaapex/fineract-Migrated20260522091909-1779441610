package org.apache.fineract.portfolio.fund.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FundNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FundNotFoundException obj = new FundNotFoundException(null);
        assertNotNull(obj);
    }
}