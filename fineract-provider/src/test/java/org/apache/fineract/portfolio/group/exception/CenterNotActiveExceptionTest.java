package org.apache.fineract.portfolio.group.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CenterNotActiveExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CenterNotActiveException obj = new CenterNotActiveException(null);
        assertNotNull(obj);
    }
}