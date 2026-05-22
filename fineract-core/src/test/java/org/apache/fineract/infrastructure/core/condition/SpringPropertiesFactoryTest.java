package org.apache.fineract.infrastructure.core.condition;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SpringPropertiesFactoryTest {

    @Test
    @DisplayName("Test abstract class exists")
    void testClassExists() throws Exception {
        assertNotNull(SpringPropertiesFactory.class);
    }
}
