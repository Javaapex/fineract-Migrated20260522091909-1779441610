package org.apache.fineract.cob.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ResetContextTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ResetContextTasklet obj = new ResetContextTasklet();
        assertNotNull(obj);
    }
}