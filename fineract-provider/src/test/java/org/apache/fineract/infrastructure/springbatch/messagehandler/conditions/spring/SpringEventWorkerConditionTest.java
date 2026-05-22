package org.apache.fineract.infrastructure.springbatch.messagehandler.conditions.spring;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SpringEventWorkerConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SpringEventWorkerCondition obj = new SpringEventWorkerCondition();
        assertNotNull(obj);
    }
}