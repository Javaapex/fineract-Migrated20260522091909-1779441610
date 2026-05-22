package org.apache.fineract.infrastructure.jobs.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateJobDetailCommandhandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateJobDetailCommandhandler obj = new UpdateJobDetailCommandhandler(null);
        assertNotNull(obj);
    }
}