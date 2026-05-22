package org.apache.fineract.infrastructure.dataqueries.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ReportRepositoryWrapper obj = new ReportRepositoryWrapper(null);
        assertNotNull(obj);
    }
}