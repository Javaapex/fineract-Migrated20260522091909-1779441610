package org.apache.fineract.adhocquery.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AdHocDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AdHocDataValidator obj = new AdHocDataValidator(null);
        assertNotNull(obj);
    }
}