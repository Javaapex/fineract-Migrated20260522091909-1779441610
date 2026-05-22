package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ContextAwareTaskDecoratorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ContextAwareTaskDecorator obj = new ContextAwareTaskDecorator();
        assertNotNull(obj);
    }
}