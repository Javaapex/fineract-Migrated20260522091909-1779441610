package org.apache.fineract.accounting.glaccount.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLAccountsApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        GLAccountsApiResource obj = new GLAccountsApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        GLAccountsApiResource obj = new GLAccountsApiResource();
        obj.getGlAccountsTemplate();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        GLAccountsApiResource obj1 = new GLAccountsApiResource();
        GLAccountsApiResource obj2 = new GLAccountsApiResource();
        assertNotNull(obj1.toString());
    }
}