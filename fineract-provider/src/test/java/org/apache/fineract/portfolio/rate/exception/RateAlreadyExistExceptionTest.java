package org.apache.fineract.portfolio.rate.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RateAlreadyExistExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RateAlreadyExistException obj = new RateAlreadyExistException("test");
        assertNotNull(obj);
    }
}