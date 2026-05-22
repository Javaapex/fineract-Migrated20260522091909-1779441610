package org.apache.fineract.infrastructure.security.utils;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DefaultSqlValidatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DefaultSqlValidator obj = new DefaultSqlValidator();
        assertNotNull(obj);
    }
}