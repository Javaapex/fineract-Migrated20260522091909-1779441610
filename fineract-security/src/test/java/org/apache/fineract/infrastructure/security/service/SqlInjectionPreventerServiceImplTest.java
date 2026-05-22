package org.apache.fineract.infrastructure.security.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SqlInjectionPreventerServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SqlInjectionPreventerServiceImpl obj = new SqlInjectionPreventerServiceImpl(null);
        assertNotNull(obj);
    }
}