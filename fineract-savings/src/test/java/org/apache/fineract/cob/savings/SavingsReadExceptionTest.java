package org.apache.fineract.cob.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsReadExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsReadException obj = new SavingsReadException(1L, null);
        assertNotNull(obj);
        obj.getId();
    }
}