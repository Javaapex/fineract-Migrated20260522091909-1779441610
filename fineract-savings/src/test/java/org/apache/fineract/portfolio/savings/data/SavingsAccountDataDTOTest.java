package org.apache.fineract.portfolio.savings.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountDataDTOTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountDataDTO obj = new SavingsAccountDataDTO(null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getClient();
        obj.getGroup();
        obj.getSavingsProduct();
        obj.getApplicationDate();
        obj.getAppliedBy();
        obj.getFmt();
    }
}