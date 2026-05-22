package org.apache.fineract.infrastructure.jobs;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TenantAwareEqualsHashCodeAdviceTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TenantAwareEqualsHashCodeAdvice obj = new TenantAwareEqualsHashCodeAdvice(null);
        assertNotNull(obj);
    }
}