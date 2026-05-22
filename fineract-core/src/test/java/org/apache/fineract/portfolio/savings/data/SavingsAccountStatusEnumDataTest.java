package org.apache.fineract.portfolio.savings.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountStatusEnumDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsAccountStatusEnumData obj = new SavingsAccountStatusEnumData();
        assertNotNull(obj);
    }
}