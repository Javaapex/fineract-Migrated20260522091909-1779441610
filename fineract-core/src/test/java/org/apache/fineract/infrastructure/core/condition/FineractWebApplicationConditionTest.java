package org.apache.fineract.infrastructure.core.condition;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractWebApplicationConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FineractWebApplicationCondition obj = new FineractWebApplicationCondition();
        assertNotNull(obj);
    }
}