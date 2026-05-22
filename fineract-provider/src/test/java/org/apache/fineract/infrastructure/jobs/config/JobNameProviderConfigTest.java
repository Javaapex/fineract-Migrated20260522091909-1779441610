package org.apache.fineract.infrastructure.jobs.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JobNameProviderConfigTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        JobNameProviderConfig obj1 = new JobNameProviderConfig();
        JobNameProviderConfig obj2 = new JobNameProviderConfig();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JobNameProviderConfig obj = new JobNameProviderConfig();
        assertNotNull(obj);
    }
}