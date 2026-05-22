package org.apache.fineract.infrastructure.core.api.jersey;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PageableParamProviderTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        PageableParamProvider obj = new PageableParamProvider();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        PageableParamProvider obj = new PageableParamProvider();
        obj.getPriority();  // should not throw
    }
}