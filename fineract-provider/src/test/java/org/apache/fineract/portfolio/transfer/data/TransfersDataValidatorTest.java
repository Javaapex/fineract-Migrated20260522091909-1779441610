package org.apache.fineract.portfolio.transfer.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransfersDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TransfersDataValidator obj = new TransfersDataValidator(null);
        assertNotNull(obj);
    }
}