package org.apache.fineract.infrastructure.core.condition;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractValidationConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FineractValidationCondition obj = new FineractValidationCondition();
        assertNotNull(obj);
    }
}