package org.apache.fineract.portfolio.group.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupingTypesApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(GroupingTypesApiConstants.class);
        assertNotNull(GroupingTypesApiConstants.CENTER_RESOURCE_NAME);
        assertNotNull(GroupingTypesApiConstants.GROUP_RESOURCE_NAME);
        assertNotNull(GroupingTypesApiConstants.COMMUNAL_BANK_RESOURCE_NAME);
        assertNotNull(GroupingTypesApiConstants.GROUP_ROLE_RESOURCE_NAME);
        assertNotNull(GroupingTypesApiConstants.GROUP_ROLE_NAME);
        assertNotNull(GroupingTypesApiConstants.GROUP_CLOSURE_REASON);
        assertNotNull(GroupingTypesApiConstants.CENTER_CLOSURE_REASON);
        assertNotNull(GroupingTypesApiConstants.roleParamName);
        assertNotNull(GroupingTypesApiConstants.groupIdParamName);
        assertNotNull(GroupingTypesApiConstants.clientIdParamName);
        assertNotNull(GroupingTypesApiConstants.groupRolesParamName);
        assertNotNull(GroupingTypesApiConstants.accountNoParamName);
        assertNotNull(GroupingTypesApiConstants.localeParamName);
        assertNotNull(GroupingTypesApiConstants.dateFormatParamName);
        assertNotNull(GroupingTypesApiConstants.idParamName);
        assertNotNull(GroupingTypesApiConstants.nameParamName);
        assertNotNull(GroupingTypesApiConstants.externalIdParamName);
        assertNotNull(GroupingTypesApiConstants.officeIdParamName);
        assertNotNull(GroupingTypesApiConstants.staffIdParamName);
        assertNotNull(GroupingTypesApiConstants.activeParamName);
    }
}