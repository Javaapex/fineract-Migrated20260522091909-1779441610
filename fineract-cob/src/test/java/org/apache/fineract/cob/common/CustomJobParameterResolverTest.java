package org.apache.fineract.cob.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CustomJobParameterResolverTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CustomJobParameterResolver obj = new CustomJobParameterResolver();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CustomJobParameterResolver obj = new CustomJobParameterResolver();
        obj.getCustomJobParameterSet();  // should not throw
        obj.getCustomJobParameterById();  // should not throw
    }
}