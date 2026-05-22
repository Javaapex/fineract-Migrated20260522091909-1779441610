package org.apache.fineract.cob.workingcapitalloan.businessstep;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanDelinquencyClassificationBusinessStepTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        WorkingCapitalLoanDelinquencyClassificationBusinessStep obj = new WorkingCapitalLoanDelinquencyClassificationBusinessStep();
        assertNotNull(obj);
        obj.setDelinquencyBucketTags(null);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        WorkingCapitalLoanDelinquencyClassificationBusinessStep obj = new WorkingCapitalLoanDelinquencyClassificationBusinessStep();
        obj.getEnumStyledName();  // should not throw
        obj.getHumanReadableName();  // should not throw
    }
}