package org.apache.fineract.useradministration.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AppUserRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AppUserRepositoryWrapper obj = new AppUserRepositoryWrapper(null);
        assertNotNull(obj);
    }
}