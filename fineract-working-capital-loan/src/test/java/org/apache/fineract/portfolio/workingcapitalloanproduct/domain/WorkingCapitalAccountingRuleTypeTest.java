package org.apache.fineract.portfolio.workingcapitalloanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalAccountingRuleTypeTest {

    @Test
    @DisplayName("Test WorkingCapitalAccountingRuleType enum values")
    void testValues() throws Exception {
        WorkingCapitalAccountingRuleType[] vals = WorkingCapitalAccountingRuleType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (WorkingCapitalAccountingRuleType v : vals) {
            assertEquals(v, WorkingCapitalAccountingRuleType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test toStringEnumOptions")
    void test_toStringEnumOptions() throws Exception {
        for (WorkingCapitalAccountingRuleType v : WorkingCapitalAccountingRuleType.values()) {
            assertNotNull(v.toStringEnumOptions());
        }
    }

    @Test
    @DisplayName("Test toData")
    void test_toData() throws Exception {
        for (WorkingCapitalAccountingRuleType v : WorkingCapitalAccountingRuleType.values()) {
            assertNotNull(v.toData());
        }
    }

    @Test
    @DisplayName("Test isCashBased")
    void test_isCashBased() throws Exception {
        for (WorkingCapitalAccountingRuleType v : WorkingCapitalAccountingRuleType.values()) {
            assertNotNull(v.isCashBased());
        }
    }
}