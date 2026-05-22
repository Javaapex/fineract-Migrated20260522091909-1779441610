package org.apache.fineract.infrastructure.documentmanagement.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ImageCreateResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ImageCreateResponse obj = new ImageCreateResponse();
        assertNotNull(obj);
    }
}