package org.apache.fineract.infrastructure.survey.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LikelihoodApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(LikelihoodApiConstants.class);
        assertNotNull(LikelihoodApiConstants.ACTIVE);
        assertNotNull(LikelihoodApiConstants.LIKELIHOOD_RESOURCE_NAME);
    }
}