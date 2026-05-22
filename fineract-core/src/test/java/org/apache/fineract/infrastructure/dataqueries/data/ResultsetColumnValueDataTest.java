package org.apache.fineract.infrastructure.dataqueries.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ResultsetColumnValueDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ResultsetColumnValueData obj = new ResultsetColumnValueData(null, null);
        assertNotNull(obj);
    }
}