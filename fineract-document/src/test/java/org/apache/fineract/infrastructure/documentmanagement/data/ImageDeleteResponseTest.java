package org.apache.fineract.infrastructure.documentmanagement.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ImageDeleteResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ImageDeleteResponse obj = new ImageDeleteResponse();
        assertNotNull(obj);
    }
}