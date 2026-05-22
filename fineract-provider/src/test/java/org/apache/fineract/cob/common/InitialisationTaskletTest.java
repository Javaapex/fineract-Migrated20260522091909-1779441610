package org.apache.fineract.cob.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InitialisationTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InitialisationTasklet obj = new InitialisationTasklet();
        assertNotNull(obj);
    }
}