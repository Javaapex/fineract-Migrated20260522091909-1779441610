package org.apache.fineract.portfolio.group.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupingTypesDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GroupingTypesDataValidator obj = new GroupingTypesDataValidator(null, null);
        assertNotNull(obj);
    }
}