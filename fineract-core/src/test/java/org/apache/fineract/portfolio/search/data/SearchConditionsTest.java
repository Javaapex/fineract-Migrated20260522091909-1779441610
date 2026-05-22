package org.apache.fineract.portfolio.search.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SearchConditionsTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SearchConditions obj = new SearchConditions(null, null, true, null);
        assertNotNull(obj);
        obj.getSearchQuery();
        obj.getSearchResource();
        obj.getExactMatch();
        obj.isClientSearch();
        obj.isGroupSearch();
        obj.isLoanSeach();
        obj.isSavingSeach();
        obj.isShareSeach();
        obj.isClientIdentifierSearch();
        obj.getHierarchy();
    }
}