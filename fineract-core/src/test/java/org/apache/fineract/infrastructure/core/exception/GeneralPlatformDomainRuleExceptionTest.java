package org.apache.fineract.infrastructure.core.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GeneralPlatformDomainRuleExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GeneralPlatformDomainRuleException obj = new GeneralPlatformDomainRuleException("test", "test", null);
        assertNotNull(obj);
    }
}