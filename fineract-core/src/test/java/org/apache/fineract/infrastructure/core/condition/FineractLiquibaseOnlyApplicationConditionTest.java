package org.apache.fineract.infrastructure.core.condition;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractLiquibaseOnlyApplicationConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FineractLiquibaseOnlyApplicationCondition obj = new FineractLiquibaseOnlyApplicationCondition();
        assertNotNull(obj);
    }
}