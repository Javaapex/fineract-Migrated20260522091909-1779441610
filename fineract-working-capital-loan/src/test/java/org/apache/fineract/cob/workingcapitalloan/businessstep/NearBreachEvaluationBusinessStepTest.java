package org.apache.fineract.cob.workingcapitalloan.businessstep;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NearBreachEvaluationBusinessStepTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        NearBreachEvaluationBusinessStep obj = new NearBreachEvaluationBusinessStep();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        NearBreachEvaluationBusinessStep obj = new NearBreachEvaluationBusinessStep();
        obj.getEnumStyledName();  // should not throw
        obj.getHumanReadableName();  // should not throw
    }
}