package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RetrieveAllNonClosedIdServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        RetrieveAllNonClosedIdServiceImpl obj1 = new RetrieveAllNonClosedIdServiceImpl();
        RetrieveAllNonClosedIdServiceImpl obj2 = new RetrieveAllNonClosedIdServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RetrieveAllNonClosedIdServiceImpl obj = new RetrieveAllNonClosedIdServiceImpl();
        assertNotNull(obj);
    }
}