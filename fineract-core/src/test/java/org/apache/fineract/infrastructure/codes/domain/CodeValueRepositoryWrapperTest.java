package org.apache.fineract.infrastructure.codes.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CodeValueRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CodeValueRepositoryWrapper obj = new CodeValueRepositoryWrapper(null);
        assertNotNull(obj);
    }
}