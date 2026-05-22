package org.apache.fineract.infrastructure.entityaccess.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityAccessWriteServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FineractEntityAccessWriteServiceImpl obj = new FineractEntityAccessWriteServiceImpl(null, null, null, null, null);
        assertNotNull(obj);
    }
}