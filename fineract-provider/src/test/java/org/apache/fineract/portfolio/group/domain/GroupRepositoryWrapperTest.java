package org.apache.fineract.portfolio.group.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GroupRepositoryWrapper obj = new GroupRepositoryWrapper(null);
        assertNotNull(obj);
    }
}