package org.apache.fineract.infrastructure.jobs.service.jobname;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SimpleJobNameProviderTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SimpleJobNameProvider obj = new SimpleJobNameProvider(null);
        assertNotNull(obj);
    }
}