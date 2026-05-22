package org.apache.fineract.infrastructure.core.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JsonQueryTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        JsonQuery obj = new JsonQuery(null, null, null);
        assertNotNull(obj);
        obj.hasParameter();
        obj.isChangeInLongParameterNamed();
        obj.isChangeInLocalDateParameterNamed();
        obj.isChangeInStringParameterNamed();
        obj.isChangeInBigDecimalParameterNamed();
        obj.isChangeInIntegerParameterNamed();
        obj.isChangeInBooleanParameterNamed();
        obj.isChangeInArrayParameterNamed();
        obj.isChangeInPasswordParameterNamed();
    }
}