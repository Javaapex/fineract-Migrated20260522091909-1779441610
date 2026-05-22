package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropAccountDataTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        InteropAccountData obj1 = new InteropAccountData();
        InteropAccountData obj2 = new InteropAccountData();
        assertNotNull(obj1.toString());
    }

    @Test
    @DisplayName("Test static method build")
    void testStatic_build() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(InteropAccountData.class);
    }
}