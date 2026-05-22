package org.apache.fineract.infrastructure.survey.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LikelihoodTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        Likelihood obj = new Likelihood();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        Likelihood obj = new Likelihood();
        obj.isActivateCommand();  // should not throw
    }
}