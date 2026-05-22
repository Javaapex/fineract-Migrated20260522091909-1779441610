package org.apache.fineract.infrastructure.survey.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LikeliHoodPovertyLineDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LikeliHoodPovertyLineData obj = new LikeliHoodPovertyLineData();
        assertNotNull(obj);
    }
}