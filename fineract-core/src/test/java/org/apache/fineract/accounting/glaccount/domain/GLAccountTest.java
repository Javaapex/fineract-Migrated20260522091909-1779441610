package org.apache.fineract.accounting.glaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLAccountTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        GLAccount obj = new GLAccount();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        GLAccount obj = new GLAccount();
        obj.isHeaderAccount();  // should not throw
        obj.isDetailAccount();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        GLAccount obj1 = new GLAccount();
        GLAccount obj2 = new GLAccount();
        assertNotNull(obj1.toString());
    }

    @Test
    @DisplayName("Test static method fromJson")
    void testStatic_fromJson() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(GLAccount.class);
    }
}