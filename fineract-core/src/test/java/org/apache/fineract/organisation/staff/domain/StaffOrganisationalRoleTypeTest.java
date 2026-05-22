package org.apache.fineract.organisation.staff.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffOrganisationalRoleTypeTest {

    @Test
    @DisplayName("Test StaffOrganisationalRoleType enum values")
    void testValues() throws Exception {
        StaffOrganisationalRoleType[] vals = StaffOrganisationalRoleType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (StaffOrganisationalRoleType v : vals) {
            assertEquals(v, StaffOrganisationalRoleType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (StaffOrganisationalRoleType v : StaffOrganisationalRoleType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (StaffOrganisationalRoleType v : StaffOrganisationalRoleType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (StaffOrganisationalRoleType v : StaffOrganisationalRoleType.values()) {
            assertNotNull(v.fromInt());
        }
    }
}