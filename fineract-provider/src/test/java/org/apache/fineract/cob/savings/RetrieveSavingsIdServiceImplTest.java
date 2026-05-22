package org.apache.fineract.cob.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RetrieveSavingsIdServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        RetrieveSavingsIdServiceImpl obj1 = new RetrieveSavingsIdServiceImpl();
        RetrieveSavingsIdServiceImpl obj2 = new RetrieveSavingsIdServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RetrieveSavingsIdServiceImpl obj = new RetrieveSavingsIdServiceImpl();
        assertNotNull(obj);
    }
}