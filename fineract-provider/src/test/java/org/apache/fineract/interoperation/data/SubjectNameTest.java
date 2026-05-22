package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SubjectNameTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SubjectName obj = new SubjectName("test", "test", "test", "test");
        assertNotNull(obj);
        obj.getFirstName();
        obj.getMiddleName();
        obj.getLastName();
        obj.getDisplayName();
    }
}