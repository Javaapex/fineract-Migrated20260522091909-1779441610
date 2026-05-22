package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountAssemblerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountAssembler obj = new SavingsAccountAssembler(null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getPivotConfigStatus();
        obj.isRelaxingDaysConfigForPivotDateEnabled();
    }
}