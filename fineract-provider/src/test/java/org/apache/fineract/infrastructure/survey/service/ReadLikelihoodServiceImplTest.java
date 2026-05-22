package org.apache.fineract.infrastructure.survey.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReadLikelihoodServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ReadLikelihoodServiceImpl obj = new ReadLikelihoodServiceImpl();
        assertNotNull(obj);
    }
}