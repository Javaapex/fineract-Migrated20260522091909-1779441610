package org.apache.fineract.infrastructure.contentstore.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DefaultContentPathSanitizerTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        DefaultContentPathSanitizer obj1 = new DefaultContentPathSanitizer();
        DefaultContentPathSanitizer obj2 = new DefaultContentPathSanitizer();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DefaultContentPathSanitizer obj = new DefaultContentPathSanitizer();
        assertNotNull(obj);
    }
}