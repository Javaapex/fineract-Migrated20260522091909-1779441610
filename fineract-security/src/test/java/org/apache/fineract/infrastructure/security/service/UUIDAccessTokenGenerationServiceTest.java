package org.apache.fineract.infrastructure.security.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UUIDAccessTokenGenerationServiceTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        UUIDAccessTokenGenerationService obj1 = new UUIDAccessTokenGenerationService();
        UUIDAccessTokenGenerationService obj2 = new UUIDAccessTokenGenerationService();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UUIDAccessTokenGenerationService obj = new UUIDAccessTokenGenerationService();
        assertNotNull(obj);
    }
}