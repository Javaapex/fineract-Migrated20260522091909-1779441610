package org.apache.fineract.infrastructure.survey.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WriteLikelihoodServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WriteLikelihoodServiceImpl obj = new WriteLikelihoodServiceImpl();
        assertNotNull(obj);
    }
}