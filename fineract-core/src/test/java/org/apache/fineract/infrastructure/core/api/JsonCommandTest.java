package org.apache.fineract.infrastructure.core.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JsonCommandTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JsonCommand obj = new JsonCommand(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.hasParameter();
        obj.hasParameterValue();
        obj.isChangeInLongParameterNamed();
        obj.isChangeInDateParameterNamed();
        obj.isChangeInTimeParameterNamed();
        obj.isChangeInLocalTimeParameterNamed();
        obj.isChangeInLocalDateTimeParameterNamed();
        obj.isChangeInLocalDateParameterNamed();
        obj.isChangeInStringParameterNamed();
        obj.isChangeInBigDecimalParameterNamedDefaultingZeroToNull();
    }
}