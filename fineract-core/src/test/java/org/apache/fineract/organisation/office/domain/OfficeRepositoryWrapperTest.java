package org.apache.fineract.organisation.office.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OfficeRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        OfficeRepositoryWrapper obj = new OfficeRepositoryWrapper(null);
        assertNotNull(obj);
    }
}