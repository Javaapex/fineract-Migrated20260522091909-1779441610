package org.apache.fineract.infrastructure.core.condition;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EnableFineractEventsConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        EnableFineractEventsCondition obj = new EnableFineractEventsCondition();
        assertNotNull(obj);
    }
}