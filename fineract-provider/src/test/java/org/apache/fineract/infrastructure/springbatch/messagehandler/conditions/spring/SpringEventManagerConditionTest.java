package org.apache.fineract.infrastructure.springbatch.messagehandler.conditions.spring;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SpringEventManagerConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SpringEventManagerCondition obj = new SpringEventManagerCondition();
        assertNotNull(obj);
    }
}