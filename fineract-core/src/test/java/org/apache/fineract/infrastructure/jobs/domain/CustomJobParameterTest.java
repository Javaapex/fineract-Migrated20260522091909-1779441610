package org.apache.fineract.infrastructure.jobs.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CustomJobParameterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CustomJobParameter obj = new CustomJobParameter();
        assertNotNull(obj);
    }
}