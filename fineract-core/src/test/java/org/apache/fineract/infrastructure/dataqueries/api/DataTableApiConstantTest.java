package org.apache.fineract.infrastructure.dataqueries.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DataTableApiConstantTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(DataTableApiConstant.class);
        assertNotNull(DataTableApiConstant.CATEGORY_PPI);
        assertNotNull(DataTableApiConstant.CATEGORY_DEFAULT);
        assertNotNull(DataTableApiConstant.categoryParamName);
        assertNotNull(DataTableApiConstant.localParamName);
        assertNotNull(DataTableApiConstant.DATATABLE_RESOURCE_NAME);
        assertNotNull(DataTableApiConstant.CREATEDAT_FIELD_NAME);
        assertNotNull(DataTableApiConstant.UPDATEDAT_FIELD_NAME);
        assertNotNull(DataTableApiConstant.allAssociateParamName);
        assertNotNull(DataTableApiConstant.repaymentScheduleAssociateParamName);
        assertNotNull(DataTableApiConstant.summaryAssociateParamName);
        assertNotNull(DataTableApiConstant.originalScheduleAssociateParamName);
        assertNotNull(DataTableApiConstant.transactionsAssociateParamName);
        assertNotNull(DataTableApiConstant.chargesAssociateParamName);
        assertNotNull(DataTableApiConstant.guarantorsAssociateParamName);
        assertNotNull(DataTableApiConstant.collateralAssociateParamName);
        assertNotNull(DataTableApiConstant.notesAssociateParamName);
        assertNotNull(DataTableApiConstant.linkedAccountAssociateParamName);
        assertNotNull(DataTableApiConstant.multiDisburseDetailsAssociateParamName);
        assertNotNull(DataTableApiConstant.futureScheduleAssociateParamName);
        assertNotNull(DataTableApiConstant.loanTermVariationsAssociateParamName);
    }
}