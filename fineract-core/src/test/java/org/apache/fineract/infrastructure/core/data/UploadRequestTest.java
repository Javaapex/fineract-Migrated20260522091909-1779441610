package org.apache.fineract.infrastructure.core.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UploadRequestTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        UploadRequest obj = new UploadRequest();
        assertNotNull(obj);
        obj.setUploadedInputStream(null);
        assertEquals(null, obj.getUploadedInputStream());
        obj.setLocale("test");
        assertEquals("test", obj.getLocale());
        obj.setDateFormat("test");
        assertEquals("test", obj.getDateFormat());
    }
}