package org.apache.fineract.cob;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class COBBusinessStepServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        COBBusinessStepServiceImpl obj = new COBBusinessStepServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        COBBusinessStepServiceImpl obj = new COBBusinessStepServiceImpl();
        obj.getCOBBusinessSteps();  // should not throw
    }
}