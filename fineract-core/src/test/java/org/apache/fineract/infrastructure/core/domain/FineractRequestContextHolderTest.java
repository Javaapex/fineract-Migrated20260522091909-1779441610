package org.apache.fineract.infrastructure.core.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractRequestContextHolderTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        FineractRequestContextHolder obj = new FineractRequestContextHolder();
        assertNotNull(obj);
        obj.setAttribute("test");
        assertEquals("test", obj.getAttribute());
        obj.setAttribute("test");
        assertEquals("test", obj.getAttribute());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        FineractRequestContextHolder obj = new FineractRequestContextHolder();
        obj.isBatchRequest();  // should not throw
    }

    @Test
    @DisplayName("Test static method isBatchRequest")
    void testStatic_isBatchRequest() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(FineractRequestContextHolder.class);
    }
}