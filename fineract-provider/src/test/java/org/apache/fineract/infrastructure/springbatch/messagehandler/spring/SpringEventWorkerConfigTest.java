package org.apache.fineract.infrastructure.springbatch.messagehandler.spring;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SpringEventWorkerConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SpringEventWorkerConfig obj = new SpringEventWorkerConfig();
        assertNotNull(obj);
    }
}