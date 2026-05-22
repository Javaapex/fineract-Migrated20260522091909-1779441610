package org.apache.fineract.organisation.staff.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffRepositoryWrapperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StaffRepositoryWrapper obj = new StaffRepositoryWrapper();
        assertNotNull(obj);
    }
}