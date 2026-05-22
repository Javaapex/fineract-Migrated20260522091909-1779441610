package org.apache.fineract.cob.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BatchBusinessStepTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        BatchBusinessStep obj = new BatchBusinessStep();
        assertNotNull(obj);
    }
}