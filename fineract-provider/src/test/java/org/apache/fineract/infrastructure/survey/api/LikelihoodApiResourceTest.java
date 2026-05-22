package org.apache.fineract.infrastructure.survey.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LikelihoodApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LikelihoodApiResource obj = new LikelihoodApiResource();
        assertNotNull(obj);
    }
}