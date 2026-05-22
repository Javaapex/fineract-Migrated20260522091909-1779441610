package org.apache.fineract.infrastructure.core.service.database;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JavaTypeTest {

    @Test
    @DisplayName("Test JavaType enum values")
    void testValues() throws Exception {
        JavaType[] vals = JavaType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (JavaType v : vals) {
            assertEquals(v, JavaType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test isPrimitive")
    void test_isPrimitive() throws Exception {
        for (JavaType v : JavaType.values()) {
            assertNotNull(v.isPrimitive());
        }
    }

    @Test
    @DisplayName("Test isBooleanType")
    void test_isBooleanType() throws Exception {
        for (JavaType v : JavaType.values()) {
            assertNotNull(v.isBooleanType());
        }
    }

    @Test
    @DisplayName("Test isByteType")
    void test_isByteType() throws Exception {
        for (JavaType v : JavaType.values()) {
            assertNotNull(v.isByteType());
        }
    }

    @Test
    @DisplayName("Test isShortType")
    void test_isShortType() throws Exception {
        for (JavaType v : JavaType.values()) {
            assertNotNull(v.isShortType());
        }
    }

    @Test
    @DisplayName("Test isIntegerType")
    void test_isIntegerType() throws Exception {
        for (JavaType v : JavaType.values()) {
            assertNotNull(v.isIntegerType());
        }
    }
}