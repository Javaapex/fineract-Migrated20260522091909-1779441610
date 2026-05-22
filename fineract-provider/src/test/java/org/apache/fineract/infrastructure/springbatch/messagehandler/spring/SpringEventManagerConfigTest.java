package org.apache.fineract.infrastructure.springbatch.messagehandler.spring;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SpringEventManagerConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SpringEventManagerConfig obj = new SpringEventManagerConfig();
        assertNotNull(obj);
    }
}