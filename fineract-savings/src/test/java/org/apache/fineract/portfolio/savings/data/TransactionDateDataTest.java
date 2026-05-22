package org.apache.fineract.portfolio.savings.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransactionDateDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TransactionDateData obj = new TransactionDateData(null);
        assertNotNull(obj);
    }
}