package org.apache.fineract.cob.exceptions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CustomJobParameterNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CustomJobParameterNotFoundException obj = new CustomJobParameterNotFoundException("test", "test", null);
        assertNotNull(obj);
    }
}