package org.apache.fineract.infrastructure.jobs.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JobDetailDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JobDetailDataValidator obj = new JobDetailDataValidator(null);
        assertNotNull(obj);
    }
}