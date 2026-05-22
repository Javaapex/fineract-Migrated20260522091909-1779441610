package org.apache.fineract.infrastructure.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AbstractPlatformDomainRuleExceptionTest {

    @Test
    @DisplayName("Test abstract class exists")
    void testClassExists() throws Exception {
        assertNotNull(AbstractPlatformDomainRuleException.class);
    }
}
