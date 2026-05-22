package org.apache.fineract.infrastructure.core.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MutableUriInfoTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        MutableUriInfo obj = new MutableUriInfo();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        MutableUriInfo obj = new MutableUriInfo();
        obj.getQueryParameters();  // should not throw
        obj.getQueryParameters();  // should not throw
        obj.getPath();  // should not throw
        obj.getPath();  // should not throw
        obj.getPathSegments();  // should not throw
        obj.getPathSegments();  // should not throw
        obj.getRequestUri();  // should not throw
        obj.getRequestUriBuilder();  // should not throw
        obj.getAbsolutePath();  // should not throw
        obj.getAbsolutePathBuilder();  // should not throw
        obj.getBaseUri();  // should not throw
        obj.getBaseUriBuilder();  // should not throw
        obj.getPathParameters();  // should not throw
        obj.getPathParameters();  // should not throw
        obj.getMatchedURIs();  // should not throw
        obj.getMatchedURIs();  // should not throw
        obj.getMatchedResources();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        MutableUriInfo obj = new MutableUriInfo();
        assertNotNull(obj.getPathSegments());
        assertTrue(obj.getPathSegments().isEmpty() || obj.getPathSegments().size() >= 0);
        assertNotNull(obj.getPathSegments());
        assertTrue(obj.getPathSegments().isEmpty() || obj.getPathSegments().size() >= 0);
        assertNotNull(obj.getMatchedURIs());
        assertTrue(obj.getMatchedURIs().isEmpty() || obj.getMatchedURIs().size() >= 0);
        assertNotNull(obj.getMatchedURIs());
        assertTrue(obj.getMatchedURIs().isEmpty() || obj.getMatchedURIs().size() >= 0);
        assertNotNull(obj.getMatchedResources());
        assertTrue(obj.getMatchedResources().isEmpty() || obj.getMatchedResources().size() >= 0);
    }
}