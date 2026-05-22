package org.apache.fineract.cob.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JobBusinessStepDetailTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JobBusinessStepDetail obj = new JobBusinessStepDetail();
        assertNotNull(obj);
    }
}