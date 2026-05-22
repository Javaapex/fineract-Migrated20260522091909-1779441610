package org.apache.fineract.infrastructure.survey.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateLikelihoodCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateLikelihoodCommandHandler obj = new UpdateLikelihoodCommandHandler(null);
        assertNotNull(obj);
    }
}