package org.apache.fineract.spm.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ResponseDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ResponseData obj = new ResponseData();
        assertNotNull(obj);
    }
}